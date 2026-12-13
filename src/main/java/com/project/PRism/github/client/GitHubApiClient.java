package com.project.PRism.github.client;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class GitHubApiClient {

    private final RestClient restClient;

    public GitHubApiClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://api.github.com")
                .defaultHeader(HttpHeaders.ACCEPT, "application/vnd.github+json")
                .defaultHeader("X-GitHub-Api-Version", "2022-11-28")
                .build();
    }

    // Fetch PR metadata
    public <T> T getPullRequest(
            String owner,
            String repo,
            int pullNumber,
            String token,
            Class<T> responseType
    ) {
        String uri = "/repos/" + owner + "/" + repo + "/pulls/" + pullNumber;
        return restClient.get()
                .uri(uri)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(responseType);
    }

    // Fetch changed files
    public <T> List<T> getPullRequestFiles(
            String owner,
            String repo,
            int pullNumber,
            String token,
            ParameterizedTypeReference<List<T>> responseType
    ) {
        String uri = "/repos/" + owner + "/" + repo + "/pulls/" + pullNumber + "/files?per_page=100";
        return restClient.get()
                .uri(uri)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(responseType);
    }

    // Fetch commits
    public <T> List<T> getPullRequestCommits(
            String owner,
            String repo,
            int pullNumber,
            String token,
            ParameterizedTypeReference<List<T>> responseType
    ) {
        String uri = "/repos/" + owner + "/" + repo + "/pulls/" + pullNumber + "/commits?per_page=100";
        return restClient.get()
                .uri(uri)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(responseType);
    }

    // Fetch file content
    public String getFileContent(
            String owner,
            String repo,
            String filePath,
            String ref,
            String token
    ) {
        String uri = "/repos/" + owner + "/" + repo + "/contents/" + filePath + "?ref=" + ref;
        return restClient.get()
                .uri(uri)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .header(HttpHeaders.ACCEPT, "application/vnd.github.raw+json")
                .retrieve()
                .body(String.class);
    }
}
