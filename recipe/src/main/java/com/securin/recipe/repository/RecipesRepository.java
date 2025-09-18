package com.securin.recipe.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.securin.recipe.model.Recipes;

@Repository
public interface RecipesRepository extends JpaSpecificationExecutor<Recipes>,JpaRepository<Recipes,Long>{
    
}
