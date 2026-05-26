package com.emanuelDev.javaCrud.database.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.engine.internal.Cascade;

import java.math.BigDecimal;

@Entity //Anota a classe como uma entidade JPA, indicando que ela representa uma tabela no banco de dados.
@Table(name = "student") //Especifica o nome da tabela no banco de dados que esta entidade irá mapear.
@Getter
@Setter
@NoArgsConstructor //Gera um construtor sem argumentos.
@AllArgsConstructor //Gera um construtor com todos os campos da classe como parâmetros.
@Builder //Gera um padrão de projeto Builder para facilitar a criação de objetos dessa classe.
public class StudentEntity {

    @Id //Indica que o campo 'id' é a chave primária da tabela.
    @GeneratedValue(strategy = GenerationType.SEQUENCE) //Especifica que o valor do campo 'id' será gerado automaticamente pelo banco de dados.
    private Long id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "email", nullable = false,  unique = true)
    private String email;
    @OneToOne
    @JoinColumn(name = "physical_assessments")
    private PhysicalAssessmentsEntity physicalAssessments; //Relacionamento One-to-One entre StudentEntity e PhysicalAssessmentsEntity, indicando que cada estudante tem uma avaliação física associada.
    //Adicionar depois o atributo de data de início

}
