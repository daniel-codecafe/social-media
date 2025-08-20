package com.daniel.social_media.mappers;

import com.daniel.social_media.dto.CommentCreateRequest;
import com.daniel.social_media.dto.CommentResponse;
import com.daniel.social_media.dto.PostCreateRequest;
import com.daniel.social_media.dto.PostResponse;
import com.daniel.social_media.models.Comment;
import com.daniel.social_media.models.Post;

public class CommentMapper {

    public static Comment toComment(CommentCreateRequest commentDTO) {
        Comment comment = new Comment();
        comment.setContents(commentDTO.contents());
        return comment;
    }

    public static CommentResponse toDTO(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getContents()
        );
    }
}