package com.pawmatch.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name="matches")
public class Match {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name="dog1_id")
    private Dog dog1;

    @ManyToOne(optional=false)
    @JoinColumn(name="dog2_id")
    private Dog dog2;

    private LocalDateTime createdAt = LocalDateTime.now();
}


