package com.example.rewrite;

import org.openrewrite.Recipe;
import org.openrewrite.java.ChangePackage;

import java.util.List;

public class ChangePackageRecipe extends Recipe {

    @Override
    public String getDisplayName() {
        return "Change package from V1 to V2";
    }

    @Override
    public String getDescription() {
        return "Changes com.example.v1 packages to com.example.v2.";
    }

    @Override
    public List<Recipe> getRecipeList() {
        return List.of(
                new ChangePackage(
                        "com.example.v1",
                        "com.example.v2",
                        true
                )
        );
    }
}