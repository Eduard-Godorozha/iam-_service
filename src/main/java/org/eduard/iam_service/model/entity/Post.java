package org.eduard.iam_service.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
@Getter
@Setter
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 500)
    private String content;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdDate =  LocalDateTime.now();

    @Column(nullable = false, columnDefinition = "integer default 0")
    private Integer likes;

    public Post(Integer id, String title, String content, LocalDateTime createdDate, Integer likes) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdDate = createdDate;
        this.likes = likes;
    }

    public Post() {
    }
}
