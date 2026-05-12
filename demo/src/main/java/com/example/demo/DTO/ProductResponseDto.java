package com.example.demo.DTO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class ProductResponseDto {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;


}
