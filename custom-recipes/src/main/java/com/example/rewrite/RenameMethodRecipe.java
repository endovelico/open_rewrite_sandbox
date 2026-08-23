package com.example.rewrite;

import org.openrewrite.ExecutionContext;
import org.openrewrite.Recipe;
import org.openrewrite.java.JavaIsoVisitor;
import org.openrewrite.java.MethodMatcher;
import org.openrewrite.java.tree.J;

public class RenameMethodRecipe extends Recipe {

    @Override
    public String getDisplayName() {
        return "Rename getFullName to fullName";
    }

    @Override
    public String getDescription() {
        return "Renames getFullName() to fullName() on User.";
    }

    @Override
    public JavaIsoVisitor<ExecutionContext> getVisitor() {
        return new JavaIsoVisitor<>() {

            private final MethodMatcher matcher =
                    new MethodMatcher(
                            "com.example.v2.User getFullName()"
                    );

            @Override
            public J.MethodInvocation visitMethodInvocation(
                    J.MethodInvocation method,
                    ExecutionContext ctx
            ) {
                J.MethodInvocation m =
                        super.visitMethodInvocation(method, ctx);

                if (matcher.matches(m)) {
                    return m.withName(m.getName().withSimpleName("fullName"));
                }

                return m;
            }
        };
    }
}