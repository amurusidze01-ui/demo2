package com.example.demo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;
    @Column(length = 250)
    private String description;
    @Enumerated(EnumType.STRING)
    private Status status;
    @ManyToOne
    private Category category;

}
