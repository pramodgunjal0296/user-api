
package com.pramod.user_api.mappers;

import com.pramod.user_api.dtos.ProductDto;
import com.pramod.user_api.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // Convert Product entity to ProductDto
    @Mapping(source = "category.id", target = "categoryId")
    ProductDto toDto(Product product);

    // Convert ProductDto to Product entity
    @Mapping(target = "category", ignore = true)
    Product toEntity(ProductDto productDto);

    // Update existing Product entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    void update(ProductDto productDto, @MappingTarget Product product);
}
