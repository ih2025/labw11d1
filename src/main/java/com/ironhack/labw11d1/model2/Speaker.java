package com.example.nurseassociation.model;

import jakarta.persistence.*;

@Entity
@Table(name = "speakers")
public class Speaker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int presentationDuration; // duración de la presentación en minutos

    @ManyToOne
    @JoinColumn(name = "conferen
