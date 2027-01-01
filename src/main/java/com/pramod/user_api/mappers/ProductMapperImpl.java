package com.pramod.user_api.mappers;

import com.pramod.user_api.dtos.ProductDto;
import com.pramod.user_api.entities.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapperImpl implements ProductMapper {
    @Override
    public ProductDto toDto(Product product) {
        return null;
    }

    @Override
    public Product toEntity(ProductDto productDto) {
        return null;
    }

    @Override
    public void update(ProductDto productDto, Product product) {

    }
    // Generated mapping methods
}