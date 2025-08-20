package com.daniel.social_media.controllers;

import com.daniel.social_media.dto.CommentCreateRequest;
import com.daniel.social_media.dto.CommentResponse;
import com.daniel.social_media.dto.PostCreateRequest;
import com.daniel.social_media.dto.PostResponse;
import com.daniel.social_media.services.CommentService;
import com.daniel.social_media.services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("comments")
@CrossOrigin(origins = "*")
public class CommentController {

    private final CommentService commentService;

    @Autowired
    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("post/{id}")
    public ResponseEntity<CommentResponse> createComment(@RequestBody CommentCreateRequest request, @PathVariable Long id) {
        CommentResponse commentResponse = commentService.createComment(id, request);
        return ResponseEntity.ok(commentResponse);
    }

    @GetMapping("post/{id}")
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Long id) {
        List<CommentResponse> commentResponses = commentService.findByPostId(id);
        return ResponseEntity.ok(commentResponses);
    }

    @GetMapping
    public ResponseEntity<List<CommentResponse>> getComments() {
        return ResponseEntity.ok(commentService.findAll());
    }
}