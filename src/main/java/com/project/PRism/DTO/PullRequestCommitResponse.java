package com.project.PRism.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public record PullRequestCommitResponse(
        String sha,
        Commit commit
) {
    public record Commit(
            String message,
            Author author
    ) {}

    public record Author(
            String name,
            String email,
            @JsonProperty("date")
            String date
    ) {}
}
