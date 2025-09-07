package com.dp.mystore.services;

import com.dp.mystore.dtos.CategoryDto;
import com.dp.mystore.dtos.ProductResponseDto;
import com.dp.mystore.dtos.ProductSummaryDto;
import com.dp.mystore.exceptions.ProductAlreadyExistsException;
import com.dp.mystore.exceptions.ProductNotFoundException;
import com.dp.mystore.models.Category;
import com.dp.mystore.models.Product;
import com.dp.mystore.repositories.CategoryRepository;
import com.dp.mystore.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service("basketService")
public class BasketService implements ProductService{

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public BasketService(ProductRepository productRepository,
                         CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductResponseDto createProduct(String title,
                                            String description,
                                            double price,
                                            String categoryName,
                                            String image,
                                            double rating) throws ProductAlreadyExistsException {
        Product prod = mapToProduct(title, description, price, image, rating);

        Optional<Category> optionalCategory = categoryRepository.findByName(categoryName);
        if (optionalCategory.isEmpty()) {
            Category category = new Category();
            category.setName(categoryName);
            category.setProducts(new ArrayList<>());
            category = categoryRepository.save(category);
            prod.setCategory(category);
        }
        else{
            prod.setCategory(optionalCategory.get());
        }
        prod = productRepository.save(prod);
        return mapToProductResponseDto(prod);
    }

    @Override
    public String deleteProduct(long id) throws ProductNotFoundException {
        Optional<Product> optionalProduct = productRepository.findById(id);

        if (optionalProduct.isPresent()) {
            productRepository.deleteById(id);
            return "Product deleted successfully";
        }
        throw new ProductNotFoundException("Product not found with id : " + id);
    }

    @Override
    public ProductResponseDto getProduct(long id) throws ProductNotFoundException {
        Optional<Product> optionalProduct = productRepository.findById(id);

        if (optionalProduct.isPresent()) {
            return mapToProductResponseDto(optionalProduct.get());
        }
        throw new ProductNotFoundException("Product not found with id : " + id);
    }

    @Override
    public List<ProductResponseDto> getProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(this::mapToProductResponseDto)
                .toList();
    }

    @Override
    public ProductResponseDto updateProduct(long id, ProductResponseDto product)
    throws ProductNotFoundException {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isEmpty()) {
            throw new ProductNotFoundException("Product not found with id : " + id);
        }

        Product existingProduct = optionalProduct.get();
        if (product.getTitle() != null) {
            existingProduct.setTitle(product.getTitle());
        }
        if (product.getDescription() != null) {
            existingProduct.setDescription(product.getDescription());
        }
        if (product.getPrice() != 0) {
            existingProduct.setPrice(product.getPrice());
        }
        if (product.getImage() != null) {
            existingProduct.setImage(product.getImage());
        }
        if (product.getRating() != 0) {
            existingProduct.setRating(product.getRating());
        }
        if (product.getCategory() != null && product.getCategory().getName() != null) {
            Optional<Category> optionalCategory
                    = categoryRepository.findByName(product.getCategory().getName());
            if (optionalCategory.isPresent()) {
                existingProduct.setCategory(optionalCategory.get());
            }
            else {
                Category category = new Category();
                category.setName(product.getCategory().getName());
                category.setProducts(new ArrayList<>());
                category = categoryRepository.save(category);
                existingProduct.setCategory(category);
            }
        }
        existingProduct = productRepository.save(existingProduct);
        return mapToProductResponseDto(existingProduct);
    }

    @Override
    public ProductResponseDto replaceProduct(long id, ProductResponseDto product) throws ProductNotFoundException {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isEmpty()) {
            throw new ProductNotFoundException("Product not found with id : " + id);
        }

        Product existingProduct = optionalProduct.get();
        existingProduct.setTitle(product.getTitle());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setImage(product.getImage());
        existingProduct.setRating(product.getRating());

            Optional<Category> optionalCategory
                    = categoryRepository.findByName(product.getCategory().getName());
            if (optionalCategory.isPresent()) {
                existingProduct.setCategory(optionalCategory.get());
            }
            else {
                Category category = new Category();
                category.setName(product.getCategory().getName());
                category.setProducts(new ArrayList<>());
                category = categoryRepository.save(category);
                existingProduct.setCategory(category);
            }

        existingProduct = productRepository.save(existingProduct);
        return mapToProductResponseDto(existingProduct);
    }

    private Product mapToProduct(String title,
                                 String description,
                                 double price,
                                 String image,
                                 double rating) throws ProductAlreadyExistsException {
        Product product = new Product();

        Optional<Product> optionalProduct
                = productRepository.findByTitle(title);

        if (optionalProduct.isPresent()) {
            throw new ProductAlreadyExistsException(
                    "Product already exists with title : " + title
            );
        }

        product.setTitle(title);
        product.setPrice(price);
        product.setDescription(description);
        product.setImage(image);
        product.setRating(rating);
        return product;
    }

    private ProductResponseDto mapToProductResponseDto(Product product) {
        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setId(product.getId());
        productResponseDto.setTitle(product.getTitle());
        productResponseDto.setPrice(product.getPrice());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setImage(product.getImage());
        productResponseDto.setRating(product.getRating());

        CategoryDto categoryDto = getCategoryDto(product);
        productResponseDto.setCategory(categoryDto);

        return productResponseDto;
    }

    private static CategoryDto getCategoryDto(Product product) {
        CategoryDto categoryDto = new CategoryDto();
        if (!product.getCategory().getProducts().isEmpty()) {
            List<ProductSummaryDto> products = new ArrayList<>();
            for (Product p : product.getCategory().getProducts()) {
                ProductSummaryDto productSummaryDto = new ProductSummaryDto();
                productSummaryDto.setId(p.getId());
                productSummaryDto.setTitle(p.getTitle());
                productSummaryDto.setPrice(p.getPrice());
                productSummaryDto.setImage(p.getImage());
                products.add(productSummaryDto);
            }

            categoryDto.setProducts(products);
        }
        else {
            categoryDto.setProducts(new ArrayList<>());
        }
        categoryDto.setId(product.getCategory().getId());
        categoryDto.setName(product.getCategory().getName());
        return categoryDto;
    }
}
