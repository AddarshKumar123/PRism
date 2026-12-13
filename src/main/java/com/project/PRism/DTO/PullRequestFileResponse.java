package com.project.PRism.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public record PullRequestFileResponse(
        String filename,
        String status,

        @JsonProperty("additions")
        int additions,

        @JsonProperty("deletions")
        int deletions,

        @JsonProperty("changes")
        int changes,

        String patch
) {}
