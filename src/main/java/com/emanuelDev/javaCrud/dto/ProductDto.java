package com.emanuelDev.javaCrud.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ProductDto {
    private String name;
    private String description;
    private BigDecimal value;
    private Integer quantity;
}
