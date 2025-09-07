package com.dp.mystore.services;

import com.dp.mystore.dtos.CategoryProductsDto;
import com.dp.mystore.dtos.CategoryResponseDto;
import com.dp.mystore.dtos.ProductSummaryDto;
import com.dp.mystore.exceptions.CategoryAlreadyExistsException;
import com.dp.mystore.exceptions.CategoryNotFoundException;
import com.dp.mystore.models.Category;
import com.dp.mystore.models.Product;
import com.dp.mystore.repositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BasketCategoryService implements CategoryService {
    private final CategoryRepository categoryRepository;

    public BasketCategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<CategoryResponseDto> getCategories() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(this::mapToCategoryResponseDto)
                .toList();
    }

    @Override
    public CategoryProductsDto getProductsByCategory(String categoryName) throws CategoryNotFoundException {
        Optional<Category> optionalCategory = categoryRepository.findByNameIgnoreCase(categoryName);

        if (optionalCategory.isEmpty()) {
            throw new CategoryNotFoundException("Category '"+ categoryName +"' not found");
        }
        Category category = optionalCategory.get();
        CategoryProductsDto categoryProductsDto = new CategoryProductsDto();
        List<Product> products = category.getProducts();

        List<ProductSummaryDto> productSummaries = products.stream()
                .map(this::mapToProductSummaryDto)
                .toList();

        categoryProductsDto.setProducts(productSummaries);
        return categoryProductsDto;
    }

    @Override
    public String renameCategory(Long id, String categoryName) throws CategoryNotFoundException {
        Optional<Category> optionalCategory = categoryRepository.findById(id);

        if (optionalCategory.isPresent()) {
            Category category = optionalCategory.get();
            String oldName = category.getName();
            category.setName(categoryName);
            categoryRepository.save(category);
            return "Category '"+ oldName.toUpperCase() +"' renamed successfully to " +
                    "'"+ categoryName.toUpperCase() +"'";
        }
        throw new CategoryNotFoundException("Category not found with id : " + id);
    }

    @Override
    public CategoryResponseDto createCategory(String name) throws CategoryAlreadyExistsException {
        name = name.trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be empty");
        }
        Optional<Category> optionalCategory = categoryRepository.findByNameIgnoreCase(name);

        if (optionalCategory.isPresent()) {
            throw new CategoryAlreadyExistsException(
                    "Category '"+ name +"' already exists"
            );
        }
        else {
            if (categoryRepository.existsByNameStartingWith(name)) {
                throw new CategoryAlreadyExistsException(
                        "Category starting with '"+ name +"' already exists"
                );
            }
        }
        Category category = new Category();
        category.setName(name);
        category.setProducts(new ArrayList<>());
        category = categoryRepository.save(category);
        return mapToCategoryResponseDto(category);
    }

    private CategoryResponseDto mapToCategoryResponseDto(Category category) {
        CategoryResponseDto categoryResponseDto = new CategoryResponseDto();
        categoryResponseDto.setId(category.getId());
        categoryResponseDto.setName(category.getName());
        categoryResponseDto.setNumberOfProducts(category.getProducts().size());
        return categoryResponseDto;
    }

    private ProductSummaryDto mapToProductSummaryDto(Product product) {
        ProductSummaryDto productSummaryDto = new ProductSummaryDto();
        productSummaryDto.setId(product.getId());
        productSummaryDto.setTitle(product.getTitle());
        productSummaryDto.setPrice(product.getPrice());
        productSummaryDto.setImage(product.getImage());
        return productSummaryDto;
    }
}
