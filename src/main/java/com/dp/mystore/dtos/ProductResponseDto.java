package com.dp.mystore.dtos;

import lombok.Data;

@Data
public class ProductResponseDto {
    private Long id;
    private String title;
    private String description;
    private double price;
    private CategoryDto category;
    private String image;
    private double rating;
}
