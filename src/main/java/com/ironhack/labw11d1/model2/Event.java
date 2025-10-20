package com.example.nurseassociation.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "events")
public abstract class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private int duration; // en horas
    private String location;
    private String title;

    @OneToMany(mappedBy = "event")
    private List<Guest> guests;

    // Getters y setters
}
