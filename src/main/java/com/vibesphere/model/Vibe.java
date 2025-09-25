package com.vibesphere.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "vibes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vibe {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User author;

    @Column(columnDefinition = "TEXT")
    private String caption;

    // S3 URL for media (image or video) - we will allow one media per vibe for simplicity
    private String mediaUrl;
    private String mediaType; // "image" or "video" or null

    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "vibe", cascade = CascadeType.ALL)
    private List<Comment> comments;

    @OneToMany(mappedBy = "vibe", cascade = CascadeType.ALL)
    private List<Mocha> mochas;
}
