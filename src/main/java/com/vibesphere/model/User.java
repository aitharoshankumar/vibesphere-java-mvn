package com.vibesphere.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false)
    private String username;

    @Column(nullable=false)
    private String password; // stored as BCrypt

    private String fullName;
    private String email;

    // S3 keys / URLs for profile image and banner
    private String profilePicUrl;
    private String bannerUrl;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Vibe> vibes;
}
