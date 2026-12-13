package com.project.PRism.github.service;

import com.project.PRism.DTO.PullRequestCommitResponse;
import com.project.PRism.DTO.PullRequestFileResponse;
import com.project.PRism.DTO.PullRequestResponse;
import com.project.PRism.github.auth.GitHubAppAuthService;
import com.project.PRism.github.auth.InstallationTokenResponse;
import com.project.PRism.github.client.GitHubApiClient;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PullRequestService {

    private final GitHubAppAuthService authService;
    private final GitHubApiClient apiClient;

    public PullRequestService(
            GitHubAppAuthService authService,
            GitHubApiClient apiClient
    ) {
        this.authService = authService;
        this.apiClient = apiClient;
    }

    public PullRequestData fetchPullRequest(
            Long installationId,
            String owner,
            String repo,
            int pullNumber
    ) {

        // 1. Generate installation token
        InstallationTokenResponse tokenResponse =
                authService.generateInstallationToken(installationId);

        String token = tokenResponse.getToken();

        // 2. Fetch PR metadata
        PullRequestResponse pr =
                apiClient.getPullRequest(
                        owner,
                        repo,
                        pullNumber,
                        token,
                        PullRequestResponse.class
                );

        // 3. Fetch changed files
        List<PullRequestFileResponse> files =
                apiClient.getPullRequestFiles(
                        owner,
                        repo,
                        pullNumber,
                        token,
                        new ParameterizedTypeReference<>() {}
                );

        // 4. Fetch commits
        List<PullRequestCommitResponse> commits =
                apiClient.getPullRequestCommits(
                        owner,
                        repo,
                        pullNumber,
                        token,
                        new ParameterizedTypeReference<>() {}
                );
        
        

        return new PullRequestData(pr, files, commits);
    }

    public record PullRequestData(
            PullRequestResponse pullRequest,
            List<PullRequestFileResponse> files,
            List<PullRequestCommitResponse> commits
    ) {}
}
