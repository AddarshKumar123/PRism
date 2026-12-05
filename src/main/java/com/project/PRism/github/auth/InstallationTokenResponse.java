package com.project.PRism.github.auth;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InstallationTokenResponse {
    
    @JsonProperty("token")
    String token;

    @JsonProperty("expires_at")
    Instant expiresAt;

    public String getToken() {
        return token;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

}
