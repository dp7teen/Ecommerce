package com.dp.mystore.services;

import com.dp.mystore.dtos.ProductResponseDto;
import com.dp.mystore.exceptions.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service("fakeStoreService")
public class FakeStoreService implements GetProductService {
    @Value("${fakestoreapi.baseuri}")
    private String baseUri;
    private final RestTemplate restTemplate;
    private final RedisTemplate<String, Object> redisTemplate;

    public FakeStoreService(RestTemplate restTemplate,
                            RedisTemplate<String, Object> redisTemplate) {
        this.restTemplate = restTemplate;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public List<ProductResponseDto> getProducts() {
        String url = baseUri + "/products";
        ProductResponseDto[] products = restTemplate.getForObject(url, ProductResponseDto[].class);
        if (products == null) {
            throw new RuntimeException("Failed to fetch products from FakeStoreAPI");
        }
        return List.of(products);
    }

    @Override
    public ProductResponseDto getProduct(long id) throws ProductNotFoundException {
        ProductResponseDto cachedResponse = (ProductResponseDto) redisTemplate.opsForValue()
                .get(String.valueOf(id));
        if (cachedResponse != null) {
            return cachedResponse;
        }

        String url = baseUri + "/products/" + id;
        ProductResponseDto product = restTemplate.getForObject(url, ProductResponseDto.class);
        if (product == null) {
            throw new ProductNotFoundException("Product with id " + id + " not found in FakeStoreAPI");
        }
        redisTemplate.opsForValue().set(String.valueOf(id), product);
        return product;
    }
}
