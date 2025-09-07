package com.dp.mystore.controllers;

import com.dp.mystore.dtos.ProductResponseDto;
import com.dp.mystore.exceptions.ProductAlreadyExistsException;
import com.dp.mystore.exceptions.ProductNotFoundException;
import com.dp.mystore.services.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/basket.com/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(@Qualifier("basketService") ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getProducts() {
        return new ResponseEntity<>(
                productService.getProducts(),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable long id)
            throws ProductNotFoundException {
        return new ResponseEntity<>(
                productService.getProduct(id),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(@RequestBody ProductResponseDto productResponseDto)
            throws ProductAlreadyExistsException {
        return new ResponseEntity<>(
                productService.createProduct(
                        productResponseDto.getTitle(),
                        productResponseDto.getDescription(),
                        productResponseDto.getPrice(),
                        productResponseDto.getCategory().getName(),
                        productResponseDto.getImage(),
                        productResponseDto.getRating()
                ),
                HttpStatus.CREATED
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable long id,
                                                            @RequestBody ProductResponseDto productResponseDto)
    throws ProductNotFoundException {
        return new ResponseEntity<>(
                productService.updateProduct(id, productResponseDto),
                HttpStatus.OK
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> replaceProduct(@PathVariable long id,
                                                            @RequestBody ProductResponseDto productResponseDto)
    throws ProductNotFoundException {
        return new ResponseEntity<>(
                productService.replaceProduct(id, productResponseDto),
                HttpStatus.OK
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable long id)
            throws ProductNotFoundException {
        return new ResponseEntity<>(
                productService.deleteProduct(id),
                HttpStatus.OK
        );
    }
}
