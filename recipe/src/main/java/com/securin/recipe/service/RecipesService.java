package com.securin.recipe.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.securin.recipe.model.Recipes;
import com.securin.recipe.repository.RecipesRepository;
import com.securin.recipe.util.RecipesSpecification;

@Service
public class RecipesService {
    @Autowired
    RecipesRepository repo;

    public void loadData() throws IOException{
        ObjectMapper objectMapper=new ObjectMapper();
        TypeReference<Map<String,Recipes>> typeReference=new TypeReference<>() {};
        InputStream inputStream=new ClassPathResource("US_recipes_null.json").getInputStream();
        Map<String,Recipes> recipesMap = objectMapper.readValue(inputStream,typeReference);

        Collection<Recipes> recipesToSave = recipesMap.values();

        recipesToSave.forEach(recipe->{
            Integer time=0;
            if(recipe.getCook_time()!=null) time=time+recipe.getCook_time();
            if(recipe.getPrep_time()!=null) time=time+recipe.getPrep_time();
            recipe.setTotal_time(time);
            if(recipe.getRating()!=null && recipe.getRating().isNaN()) recipe.setRating(null);
            if(recipe.getCalories()!=null && recipe.getCalories().isNaN()) recipe.setCalories(null);
            
            if(recipe.getNutrients()!=null && recipe.getNutrients().getCalories()!=null) {
                String caloriesStr = recipe.getNutrients().getCalories().split(" ")[0];
                Double calories = Double.parseDouble(caloriesStr);
                recipe.setCalories(calories);
            }
            
        });
        
        repo.saveAll(recipesToSave);
        System.out.println("data loaded");
    }

    public Map<String ,Object> getRecipes(int page,int limit){
        Sort sort=Sort.by("rating").descending();
        Pageable pageable= PageRequest.of(page-1,limit,sort);
        Page<Recipes> response = repo.findAll(pageable);
        Map<String,Object> result=new HashMap<>();
        result.put("page", page);
        result.put("limit", limit);
        result.put("total pages",response.getTotalPages());
        result.put("data", response.getContent());
        return result;
    }

    public Map<String,Object> getSearchRecipes(String calories,String title,String total_time,String rating,String cuisine){
        Map<String,Object> result= new HashMap<>();
        Sort sort=Sort.by("rating").descending();
        Specification spec = RecipesSpecification.caloriesFilter(calories)
        .and(RecipesSpecification.cuisineContains(cuisine))
        .and(RecipesSpecification.titleContains(title))
        .and(RecipesSpecification.totalTimeFilter(total_time));
        List<Recipes> response=repo.findAll(spec);
        result.put("data", response);
        return result;
    }
    
}
