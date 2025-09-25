package com.vibesphere.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mochas", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"vibe_id","user_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Mocha {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Vibe vibe;

    @ManyToOne
    private User user;
}
