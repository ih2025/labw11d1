package com.example.nurseassociation.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "chapters")
public class Chapter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String district;

    // Uno-a-uno: un Chapter tiene un presidente
    @OneToOne
    @JoinColumn(name = "president_id")
    private Member president;

    // Uno-a-muchos: un Chapter tiene muchos miembros
    @OneToMany(mappedBy = "chapter")
    private List<Member> members;

    // Getters y setters
} // Getters y Setters
public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public GuestStatus getStatus() {
    return status;
}

public void setStatus(GuestStatus status) {
    this.status = status;
}

public Event getEvent() {
    return event;
}

public void setEvent(Event event) {
    this.event = event;
}


