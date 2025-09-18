package com.securin.recipe.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import com.securin.recipe.service.RecipesService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RecipesController {
    @Autowired
    RecipesService service;

    @GetMapping("/load_data")
    public void loadData(){
        try{
            service.loadData();
            System.out.println("Data Loaded successfully");
        }
        catch(Exception e){
            System.out.println("Data Loading failed"+e.getMessage());
        }
    }
    
    @GetMapping("/recipes")
    public Map<String,Object> getRecipes(@RequestParam(defaultValue = "1") int page,@RequestParam(defaultValue = "10") int limit) {
        System.out.println("null");
        return service.getRecipes(page,limit);
    }

    @GetMapping("/recipes/search")
    public Map<String,Object> getSearchRecipes(
    @RequestParam(required = false) String calories,
    @RequestParam(required = false) String title,
    @RequestParam(required = false) String total_time,
    @RequestParam(required = false) String rating,
    @RequestParam(required = false) String cuisine
    ) {
        return service.getSearchRecipes(calories, title,total_time,rating,cuisine);
    }
    
    
}
