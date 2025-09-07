package com.dp.mystore.dtos;

import lombok.Data;

import java.util.List;

@Data
public class CategoryDto {
    private Long id;
    private String name;
    private List<ProductSummaryDto> products;
}
