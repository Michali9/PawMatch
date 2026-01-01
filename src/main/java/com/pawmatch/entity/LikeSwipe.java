package com.pawmatch.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name="likes")
public class LikeSwipe {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name="from_dog_id")
    private Dog fromDog;

    @ManyToOne(optional=false)
    @JoinColumn(name="to_dog_id")
    private Dog toDog;

    @Column(nullable=false)
    private String value; // "like" / "dislike"

    private LocalDateTime createdAt = LocalDateTime.now();
}
