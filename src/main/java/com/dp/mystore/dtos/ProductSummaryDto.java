package com.dp.mystore.dtos;

import lombok.Data;

@Data
public class ProductSummaryDto {
    private Long id;
    private String title;
    private double price;
    private String image;
}
