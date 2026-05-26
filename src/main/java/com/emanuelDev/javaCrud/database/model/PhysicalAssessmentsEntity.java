package com.emanuelDev.javaCrud.database.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity //Anota a classe como uma entidade JPA, indicando que ela representa uma tabela no banco de dados.
@Table(name = "physical_assessments") //Especifica o nome da tabela no banco de dados que esta entidade irá mapear.
@Getter
@Setter
@NoArgsConstructor //Gera um construtor sem argumentos.
@AllArgsConstructor //Gera um construtor com todos os campos da classe como parâmetros.
@Builder //Gera um padrão de projeto Builder para facilitar a criação de objetos dessa classe.
public class PhysicalAssessmentsEntity {

    @Id //Indica que o campo 'id' é a chave primária da tabela.
    @GeneratedValue(strategy = GenerationType.SEQUENCE) //Especifica que o valor do campo 'id' será gerado automaticamente pelo banco de dados.
    private Long id;
    @Column(name = "weight", nullable = false)
    private BigDecimal weight;
    @Column(name = "height", nullable = false)
    private BigDecimal height;
    @Column(name = "fat_percentage", nullable = false) //Especifica o nome da coluna no banco de dados e indica que ela não pode ser nula.
    private String fatPercentage;

}
