package com.project.PRism.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public record PullRequestResponse(
        int number,
        String title,
        String body,
        String state,

        @JsonProperty("html_url")
        String htmlUrl,

        Branch head,
        Branch base
) {
    public record Branch(
            String ref,
            String sha,
            Repository repo
    ) {}

    public record Repository(
            @JsonProperty("full_name")
            String fullName
    ) {}
}
