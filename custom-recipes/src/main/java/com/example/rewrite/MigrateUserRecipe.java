package com.example.rewrite;

import org.openrewrite.Recipe;

import java.util.List;

public class MigrateUserRecipe extends Recipe {

    @Override
    public String getDisplayName() {
        return "Migrate User API from V1 to V2";
    }

    @Override
    public String getDescription() {
        return "Migrates the User API from version 1 to version 2.";
    }

    @Override
    public List<Recipe> getRecipeList() {
        return List.of(
                new ChangePackageRecipe(),
                new RenameMethodRecipe()
        );
    }
}