package com.emanuelDev.javaCrud.database.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "workout")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @Column(name = "name", nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentEntity student; //Relacionamento Many-to-One entre WorkoutEntity e StudentEntity, indicando que um estudante pode ter vários treinos associados, mas cada treino pertence a um único estudante.


    @ManyToMany
    @JoinTable(name = "workout_exercise",
            joinColumns = @JoinColumn(name = "workout_id"), //Coluna que representa a chave estrangeira para a entidade WorkoutEntity na tabela de junção.
            inverseJoinColumns = @JoinColumn(name = "exercise_id") //Coluna que representa a chave estrangeira para a entidade ExerciseEntity na tabela de junção.
    )
    private Set<ExerciseEntity> exercises = new HashSet<>(); //Relacionamento Many-to-Many entre WorkoutEntity e ExerciseEntity, indicando que um treino pode incluir vários exercícios e um exercício pode fazer parte de vários treinos.

}
