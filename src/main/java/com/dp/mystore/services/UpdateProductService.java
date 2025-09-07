package com.dp.mystore.services;

import com.dp.mystore.dtos.ProductResponseDto;
import com.dp.mystore.exceptions.ProductNotFoundException;
import org.springframework.stereotype.Service;

@Service
public interface UpdateProductService{
    ProductResponseDto updateProduct(long id, ProductResponseDto product) throws ProductNotFoundException;

    ProductResponseDto replaceProduct(long id, ProductResponseDto product) throws ProductNotFoundException;
}
