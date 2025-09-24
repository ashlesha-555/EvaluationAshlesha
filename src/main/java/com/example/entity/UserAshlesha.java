package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                   // generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor      // generates a no-args constructor
@AllArgsConstructor    // generates an all-args constructor
public class UserAshlesha {
    private Long id;
    private String name;
    private String email;
}
