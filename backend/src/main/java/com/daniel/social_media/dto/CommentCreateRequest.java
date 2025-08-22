package com.daniel.social_media.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CommentCreateDTO(
     String contents,
     @JsonProperty("author_id")
     Long authorId
) {}
