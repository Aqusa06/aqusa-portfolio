
package com.aqusa.portfolio.model;

public class Project {

    private String title;
    private String techStack;
    private String description;
    private String githubUrl;

    public Project(String title, String techStack,
                   String description, String githubUrl) {
        this.title = title;
        this.techStack = techStack;
        this.description = description;
        this.githubUrl = githubUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getTechStack() {
        return techStack;
    }

    public String getDescription() {
        return description;
    }

    public String getGithubUrl() {
        return githubUrl;
    }
}
