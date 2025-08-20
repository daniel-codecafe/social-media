package com.daniel.social_media.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;

public class AccountResponse {
    private Long id;
    private String username;
    @JsonProperty("display_name")
    private String displayName;
    @JsonProperty("creation_date")
    private OffsetDateTime creationDate;

    public AccountResponse(Long id, String name, String displayName, OffsetDateTime creationDate) {
        this.id = id;
        this.username = name;
        this.displayName = displayName;
        this.creationDate = creationDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String name) {
        this.username = name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public OffsetDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(OffsetDateTime creationDate) {
        this.creationDate = creationDate;
    }
}
