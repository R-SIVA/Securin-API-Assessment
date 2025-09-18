package com.securin.recipe.util;

import org.springframework.data.jpa.domain.Specification;

import com.securin.recipe.model.Recipes;

public class RecipesSpecification {
    public static Specification<Recipes> titleContains(String title){
        return (root, query, cb) -> 
        title == null ? null : cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%");
    } 

    public static Specification<Recipes> cuisineContains(String cuisine){
        return (root, query, cb) ->
        cuisine == null ? null : cb.equal(cb.lower(root.get("cuisine")), cuisine.toLowerCase());
    }

    public static Specification<Recipes> ratingFilter(String expression){
        return numericFilter("rating", expression);
    }

    public static Specification<Recipes> caloriesFilter(String expression){
        // if(expression!=null)
        return numericFilter("calories", expression);
        // expression = expression.replaceAll("(?i)(kcal|cal)", "").trim();
    }

    public static Specification<Recipes> totalTimeFilter(String expression){
        return numericFilter("total_time", expression);
    }

    public static Specification<Recipes> numericFilter(String field, String expression){
        return (root, query, cb) -> {
            if(expression==null) return null;
            if(expression.startsWith(">=")){
                return cb.greaterThanOrEqualTo(root.get(field), Double.valueOf(expression.substring((2))));
            }

            else if(expression.startsWith("<=")){
                return cb.lessThanOrEqualTo(root.get(field), Double.valueOf(expression.substring((2))));
            }

            else if(expression.startsWith(">")){
                return cb.greaterThan(root.get(field), Double.valueOf(expression.substring(1)));
            }

            else if(expression.startsWith("<")){
                return cb.lessThan(root.get(field), Double.valueOf(expression.substring(1)));
            }
            
            else{
                return cb.equal(root.get(field), Double.valueOf(expression));
            }


        };
    }
}
