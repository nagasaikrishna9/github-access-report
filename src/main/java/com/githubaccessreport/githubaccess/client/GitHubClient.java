package com.githubaccessreport.githubaccess.client;

import com.githubaccessreport.githubaccess.config.GitHubConfig;
import com.githubaccessreport.githubaccess.model.Collaborator;
import com.githubaccessreport.githubaccess.model.Repository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class GitHubClient {

    private final RestTemplate restTemplate;
    private final GitHubConfig gitHubConfig;

    @Value("${github.api.per-page}")
    private int perPage;
    public List<Repository> fetchAllRepositories(String orgName) {
        List<Repository> allRepos = new ArrayList<>();
        int page = 1;
        while (true) {
            String url = gitHubConfig.getBaseUrl()
                    + "/orgs/" + orgName
                    + "/repos?per_page=" + perPage
                    + "&page=" + page
                    + "&type=all";
            try {
                ResponseEntity<List<Repository>> response = restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<List<Repository>>() {}
                );
                List<Repository> pageResult = response.getBody();
                if (pageResult == null || pageResult.isEmpty()) break;
                allRepos.addAll(pageResult);
                page++;
            } catch (HttpClientErrorException.NotFound e) {
                throw new RuntimeException("Organization not found: " + orgName);

            } catch (HttpClientErrorException.Unauthorized e) {
                throw new RuntimeException("Invalid GitHub token. Please check your token.");

            } catch (Exception e) {
                log.error("Error fetching repos: {}", e.getMessage());
                break;
            }
        }
        return allRepos;
    }
    public List<Collaborator> fetchCollaborators(String orgName, String repoName) {
        List<Collaborator> allCollaborators = new ArrayList<>();
        int page = 1;
        while (true) {
            String url = gitHubConfig.getBaseUrl()
                    + "/repos/" + orgName + "/" + repoName
                    + "/collaborators?per_page=" + perPage
                    + "&page=" + page
                    + "&affiliation=all";
            try {
                ResponseEntity<List<Collaborator>> response = restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<List<Collaborator>>() {}
                );
                List<Collaborator> pageResult = response.getBody();
                if (pageResult == null || pageResult.isEmpty()) break;
                allCollaborators.addAll(pageResult);
                page++;
            } catch (Exception e) {
                log.warn("Skipping repo {}: {}", repoName, e.getMessage());
                break;
            }
        }
        return allCollaborators;
    }
}