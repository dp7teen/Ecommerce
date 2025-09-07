package com.dp.mystore.services;

import com.dp.mystore.dtos.ProductResponseDto;
import com.dp.mystore.exceptions.ProductAlreadyExistsException;
import com.dp.mystore.exceptions.ProductNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService extends CreationalProductService,
        UpdateProductService, GetProductService{

}
