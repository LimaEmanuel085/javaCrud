package com.emanuelDev.javaCrud.database.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ProductEntity {
    private Integer id;
    private String name;
    private String description;
    private BigDecimal value;
    private Integer quantity;
}
