package com.securin.recipe.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;

@Data
@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
public class Recipes {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String cuisine;
    private String title;
    private Double rating;
    private Integer prep_time;
    private Integer cook_time;
    private Integer total_time;
    private Double calories;
    @Lob
    private String description;
    @Embedded
    @AttributeOverrides({
    @AttributeOverride(name="calories",column = @Column(name="nutrients_calories"))
    })
    private Nutrients nutrients;
    private String serves;

}
