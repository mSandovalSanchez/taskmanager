package com.example.taskmanager.taskmanager.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Relación opcional con usuarios
    @ManyToMany(mappedBy = "roles")
    private Set<User> users;

    
    public Role(String name) {
        this.name = name;
    }
}