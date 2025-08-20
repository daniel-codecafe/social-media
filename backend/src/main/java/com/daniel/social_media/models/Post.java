package com.daniel.social_media.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Data
public class Post {

    @Id
    @GeneratedValue
    @Column(name = "post_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name="author_id")
    private Account author;

    private String title;

    private String contents;

    @Column(name = "creation_date")
    private OffsetDateTime creationDate;

    @Column(name = "edit_date")
    private OffsetDateTime editDate;

    @OneToMany(mappedBy = "post")
    private List<Comment> comments;

    @ManyToMany
    @JoinTable(
            name = "post_likes",
            joinColumns = @JoinColumn(name = "post_id"),
            inverseJoinColumns = @JoinColumn(name = "account_id")
    )
    private List<Account> likes;
}
