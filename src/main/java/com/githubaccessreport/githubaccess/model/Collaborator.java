package com.githubaccessreport.githubaccess.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Collaborator {
    @JsonProperty("login")
    private String username;
    private Permissions permissions;
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Permissions {
        private boolean admin;
        private boolean push;
        private boolean pull;
    }
    public String getAccessLevel() {
        if (permissions == null) return "read";
        if (permissions.isAdmin()) return "admin";
        if (permissions.isPush()) return "write";
        return "read";
    }
}