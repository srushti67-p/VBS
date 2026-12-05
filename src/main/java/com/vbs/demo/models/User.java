package com.vbs.demo.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Makes table, and declares this file as main table file
@AllArgsConstructor // Makes constructor With All parameters
@NoArgsConstructor // Makes constructor With No parameters
@Data // Makes Getter-Setter
public class User
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(nullable = false, unique = true)
    String username;

    @Column(nullable = false)
    String password;

    @Column(nullable = false, unique = true)
    String email;

    @Column(nullable = false)
    String name;

    @Column(nullable = false)
    String role;

    @Column(nullable = false)
    double balance;
}