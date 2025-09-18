package com.securin.recipe.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
@JsonIgnoreProperties(ignoreUnknown = true)
public class Nutrients {
    private String calories;
    private String carbhohydrateContent;
    private String cholestrolContent;
    private String fiberContent;
    private String saturatedFatContent;
    private String sodiumContent;
    private String fatContent;

}
