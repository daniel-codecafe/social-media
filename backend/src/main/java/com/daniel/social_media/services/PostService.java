package com.daniel.social_media.services;

import com.daniel.social_media.dto.AccountCreateRequest;
import com.daniel.social_media.dto.AccountResponse;
import com.daniel.social_media.dto.PostCreateRequest;
import com.daniel.social_media.dto.PostResponse;
import com.daniel.social_media.mappers.PostMapper;
import com.daniel.social_media.models.Account;
import com.daniel.social_media.models.Post;
import com.daniel.social_media.repositories.AccountRepository;
import com.daniel.social_media.repositories.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final AccountRepository accountRepository;
    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository, AccountRepository accountRepository) {
        this.postRepository = postRepository;
        this.accountRepository = accountRepository;
    }

    public PostResponse createPost(PostCreateRequest postCreateRequest) {
        Post post = PostMapper.toPost(postCreateRequest);
        post.setCreationDate(OffsetDateTime.now());
        Account account = this.accountRepository.findById(postCreateRequest.authorId()).get();
        post.setAuthor(account);
        return PostMapper.toDTO(this.postRepository.save(post));
    }

   public List<PostResponse> findAll() {
        return this.postRepository.findAll()
                .stream()
                .map(PostMapper::toDTO)
                .toList();
    }

    public Optional<PostResponse> findById(Long id) {
        return this.postRepository.findById(id)
                .map(PostMapper::toDTO);
    }
}
