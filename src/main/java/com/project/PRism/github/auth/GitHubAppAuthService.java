package com.project.PRism.github.auth;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GitHubAppAuthService {
    private final GitHubJwtService jwtService;
    private final RestClient restclient;
    
    public GitHubAppAuthService(GitHubJwtService jwtService) {
        this.jwtService = jwtService;
        this.restclient = RestClient.create();
    }
    
    public InstallationTokenResponse generateInstallationToken(Long installationId){
        if (installationId == null || installationId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid GitHub installation ID"
            );
        }

        String jwt=jwtService.generateJwt();

        InstallationTokenResponse response = restclient.post()
                .uri("https://api.github.com/app/installations/{installationId}/access_tokens", installationId)
                .header("Authorization", "Bearer " + jwt)
                .header("Accept", "application/vnd.github+json")
                .header("X-GitHub-Api-Version", "2022-11-28")
                .retrieve()
                .body(InstallationTokenResponse.class);
        
        if (response == null) {
            throw new IllegalStateException(
                    "GitHub returned an empty installation token response"
            );
        }
        
        return response;
    }
}

