package com.dp.mystore.services;

import com.dp.mystore.dtos.CategoryProductsDto;
import com.dp.mystore.dtos.CategoryResponseDto;
import com.dp.mystore.exceptions.CategoryAlreadyExistsException;
import com.dp.mystore.exceptions.CategoryNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {
    List<CategoryResponseDto> getCategories();

    CategoryProductsDto getProductsByCategory(String categoryName) throws CategoryNotFoundException;

    String renameCategory(Long id, String categoryName) throws CategoryNotFoundException;

    CategoryResponseDto createCategory(String name) throws CategoryAlreadyExistsException;
}
