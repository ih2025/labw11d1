package com.example.nurseassociation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "expositions")
public class Exposition extends Event {
    // No necesita propiedades adicionales
}
