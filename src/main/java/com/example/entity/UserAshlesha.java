package com.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                   // generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor      // generates a no-args constructor
@AllArgsConstructor
@Entity
@Table(name="Evaluation")
// generates an all-args constructor
public class UserAshlesha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;
    private String email;
}
