package com.dp.mystore.services;

import com.dp.mystore.dtos.ProductResponseDto;
import com.dp.mystore.exceptions.ProductAlreadyExistsException;
import com.dp.mystore.exceptions.ProductNotFoundException;
import org.springframework.stereotype.Service;

@Service
public interface CreationalProductService {
    ProductResponseDto createProduct(String title,
                                     String description,
                                     double price,
                                     String categoryName,
                                     String image,
                                     double rating) throws ProductAlreadyExistsException;

    String deleteProduct(long id) throws ProductNotFoundException;
}
