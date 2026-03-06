package com.githubaccessreport.githubaccess.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccessReport {
    private String organization;
    private LocalDateTime generatedAt;
    private int totalRepositories;
    private int totalUsers;
    private Map<String, List<UserRepoAccess>> userAccessMap;
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserRepoAccess {
        private String repositoryName;
        private String repositoryUrl;
        private String accessLevel;
        private String visibility;
    }
}