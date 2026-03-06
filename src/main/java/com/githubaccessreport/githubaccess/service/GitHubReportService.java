package com.githubaccessreport.githubaccess.service;

import com.githubaccessreport.githubaccess.client.GitHubClient;
import com.githubaccessreport.githubaccess.model.AccessReport;
import com.githubaccessreport.githubaccess.model.Collaborator;
import com.githubaccessreport.githubaccess.model.Repository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class GitHubReportService {

    private final GitHubClient gitHubClient;

    public AccessReport generateAccessReport(String orgName) {
        List<Repository> repos = gitHubClient.fetchAllRepositories(orgName);
        log.info("Total repos found: {}", repos.size());
        Map<String, List<AccessReport.UserRepoAccess>> userAccessMap = new HashMap<>();
        for (Repository repo : repos) {
            List<Collaborator> collaborators =
                    gitHubClient.fetchCollaborators(orgName, repo.getName());

            for (Collaborator collaborator : collaborators) {
                String username = collaborator.getUsername();
                AccessReport.UserRepoAccess access = AccessReport.UserRepoAccess.builder()
                        .repositoryName(repo.getName())
                        .repositoryUrl(repo.getHtmlUrl())
                        .accessLevel(collaborator.getAccessLevel())
                        .visibility(repo.getVisibility())
                        .build();
                userAccessMap
                        .computeIfAbsent(username, k -> new ArrayList<>())
                        .add(access);
            }
        }
        return AccessReport.builder()
                .organization(orgName)
                .generatedAt(LocalDateTime.now())
                .totalRepositories(repos.size())
                .totalUsers(userAccessMap.size())
                .userAccessMap(userAccessMap)
                .build();
    }
}