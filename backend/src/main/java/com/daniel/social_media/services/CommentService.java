package com.daniel.social_media.services;

import com.daniel.social_media.dto.CommentCreateRequest;
import com.daniel.social_media.dto.CommentResponse;
import com.daniel.social_media.dto.PostCreateRequest;
import com.daniel.social_media.dto.PostResponse;
import com.daniel.social_media.mappers.CommentMapper;
import com.daniel.social_media.mappers.PostMapper;
import com.daniel.social_media.models.Account;
import com.daniel.social_media.models.Comment;
import com.daniel.social_media.models.Post;
import com.daniel.social_media.repositories.AccountRepository;
import com.daniel.social_media.repositories.CommentRepository;
import com.daniel.social_media.repositories.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    private final AccountRepository accountRepository;
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    @Autowired
    public CommentService(CommentRepository commentRepository, PostRepository postRepository, AccountRepository accountRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.accountRepository = accountRepository;
    }

    public CommentResponse createComment(Long postId, CommentCreateRequest commentCreateRequest) {
        Comment comment = CommentMapper.toComment(commentCreateRequest);
        Account account = this.accountRepository.findById(commentCreateRequest.authorId()).get();
        Post post = this.postRepository.findById(postId).get();
        comment.setPost(post);
        comment.setAuthor(account);
        return CommentMapper.toDTO(this.commentRepository.save(comment));
    }

    public List<CommentResponse> findByPostId(Long postId) {
        List<CommentResponse> commentResponses = this.commentRepository.findByPostId(postId)
                .stream()
                .map(CommentMapper::toDTO)
                .toList();

        return commentResponses;
    }

   public List<CommentResponse> findAll() {
        return this.commentRepository.findAll()
                .stream()
                .map(CommentMapper::toDTO)
                .toList();
    }

    public Optional<CommentResponse> findById(Long id) {
        return this.commentRepository.findById(id)
                .map(CommentMapper::toDTO);
    }
}
