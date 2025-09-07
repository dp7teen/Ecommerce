package com.dp.mystore.services;

import com.dp.mystore.dtos.ProductResponseDto;
import com.dp.mystore.exceptions.ProductNotFoundException;

import java.util.List;

public interface GetProductService {
    ProductResponseDto getProduct(long id) throws ProductNotFoundException;

    List<ProductResponseDto> getProducts();
}
