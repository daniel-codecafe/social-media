package com.daniel.social_media.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AccountCreateRequest (
        String username,
        String password,
        @JsonProperty("display_name")
        String displayName
) {}
