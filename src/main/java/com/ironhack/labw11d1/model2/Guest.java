package com.example.nurseassociation.model;

import jakarta.persistence.*;

@Entity
@Table(name = "guests")
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private GuestStatus status;

    // Muchos-a-uno: un invitado pertenece a un evento
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    // Getters y setters
}
