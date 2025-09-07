package com.dp.mystore.dtos;

import lombok.Data;

@Data
public class CategoryResponseDto {
    private Long id;
    private String name;
    private int numberOfProducts;
}
