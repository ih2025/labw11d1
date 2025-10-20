package com.example.nurseassociation.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "conferences")
public class Conference extends Event {

    @OneToMany(mappedBy = "conference", cascade = CascadeType.ALL)
    private List<Speaker> speakers;

    // Getters y Setters
    public List<Speaker> getSpeakers() {
        return speakers;
    }

    public void setSpeakers(List<Speaker> speakers) {
        this.speakers = speakers;
    }
}
