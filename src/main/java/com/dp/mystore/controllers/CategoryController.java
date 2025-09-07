package com.dp.mystore.controllers;

import com.dp.mystore.dtos.CategoryProductsDto;
import com.dp.mystore.dtos.CategoryResponseDto;
import com.dp.mystore.exceptions.CategoryAlreadyExistsException;
import com.dp.mystore.exceptions.CategoryNotFoundException;
import com.dp.mystore.services.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/basket.com/api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<CategoryResponseDto>> getCategories() {
        return new ResponseEntity<>(
                categoryService.getCategories(),
                HttpStatus.OK
        );
    }

    @GetMapping
    public ResponseEntity<CategoryProductsDto> getProductsByCategory(@RequestParam(name = "category") String categoryName)
    throws CategoryNotFoundException {
        return new ResponseEntity<>(
                categoryService.getProductsByCategory(categoryName),
                HttpStatus.OK
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<String> renameCategory(@PathVariable Long id,
                                                 @RequestParam(name = "category") String name) throws CategoryNotFoundException {
        return new ResponseEntity<>(
                categoryService.renameCategory(id, name),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<CategoryResponseDto> createCategory(@RequestBody CategoryResponseDto categoryDto)
    throws CategoryAlreadyExistsException {
        return new ResponseEntity<>(
                categoryService.createCategory(categoryDto.getName()),
                HttpStatus.CREATED
        );
    }
}
