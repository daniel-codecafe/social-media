package com.daniel.social_media.mappers;

import com.daniel.social_media.dto.PostCreateRequest;
import com.daniel.social_media.dto.PostResponse;
import com.daniel.social_media.models.Post;

public class PostMapper {

    public static Post toPost(PostCreateRequest postDTO) {
        Post post = new Post();
        post.setTitle(postDTO.title());
        post.setContents(postDTO.contents());
        return post;
    }

    public static PostResponse toDTO(Post post) {
        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContents()
        );
    }
}