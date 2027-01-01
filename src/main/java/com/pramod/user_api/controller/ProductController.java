package com.pramod.user_api.controller;

import com.pramod.user_api.dtos.ProductDto;
import com.pramod.user_api.entities.Product;
import com.pramod.user_api.mappers.ProductMapper;
import com.pramod.user_api.repositories.CategoryRepository;
import com.pramod.user_api.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@AllArgsConstructor

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;

    @GetMapping
    public Iterable<ProductDto> getAllProducts(@RequestParam(required = false, name = "categoryId") Byte categoryId){
        List<Product> products;
        if(categoryId != null){
            products = productRepository.findByCategoryId(categoryId);
        }else{
            products = productRepository.findAllWithCategory();
        }
        return products.stream().map(productMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Byte id){
        var product = productRepository.findById(id).orElse(null);
        if(product == null){
            return ResponseEntity.notFound().build();
        }
        var productDto = productMapper.toDto(product);
        return ResponseEntity.ok(productDto);
    }

    @PostMapping
    @Transactional
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto, UriComponentsBuilder uriBuilder){

        if(productDto.getCategoryId() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"CategoryId is required");
        }
        var category = categoryRepository.findById(productDto.getCategoryId()).orElseThrow(()-> new ResponseStatusException(HttpStatus.BAD_REQUEST,"Category not found"));
        var product = productMapper.toEntity(productDto);
        product.setCategory(category);

        var savedProduct = productRepository.save(product);
        productDto.setId(Long.valueOf(savedProduct.getId()));

        var uri = uriBuilder.path("/products/{id}").buildAndExpand(savedProduct.getId()).toUri();
        return ResponseEntity.created(uri).body(productDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Byte id,@RequestBody ProductDto productDto){
        var existingProduct = productRepository.findById(id).orElse(null);
        if(existingProduct == null){
            return ResponseEntity.notFound().build();
        }

        if (productDto.getCategoryId() != null){
            var category = categoryRepository.findById(productDto.getCategoryId()).orElseThrow(()-> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category not found"));
            existingProduct.setCategory(category);
        }
        productMapper.update(productDto,existingProduct);
        productRepository.save(existingProduct);

        var updatedProductDto = productMapper.toDto(existingProduct);
        return ResponseEntity.ok(updatedProductDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Byte id){
        var existingProduct = productRepository.findById(id).orElse(null);
        if(existingProduct == null){
            return ResponseEntity.notFound().build();
        }
        productRepository.delete(existingProduct);
        return ResponseEntity.noContent().build();
    }


}
