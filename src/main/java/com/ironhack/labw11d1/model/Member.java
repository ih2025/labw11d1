package com.example.nurseassociation.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private MemberStatus status;

    private LocalDate renewalDate;

    // Many-to-One: un miembro pertenece a un Chapter
    @ManyToOne
    @JoinColumn(name = "chapter_id")
    private Chapter chapter;

    // Getters y setters
}
