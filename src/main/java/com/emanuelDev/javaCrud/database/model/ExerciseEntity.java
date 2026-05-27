package com.emanuelDev.javaCrud.database.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exercices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExerciseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "muscular_group", nullable = false)
    private String muscularGroup;

}
