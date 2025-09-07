package com.dp.mystore.dtos;

import lombok.Data;
import org.apache.catalina.LifecycleState;

import java.util.List;


@Data
public class CategoryProductsDto {
    private List<ProductSummaryDto> products;
}