package com.pramod.user_api.repositories;

import com.pramod.user_api.entities.Product;

import java.math.BigDecimal;
import java.util.List;

public interface ProductCriteriaRepository {
    List<Product> findProductsByCriteria(
            String name,
            BigDecimal minPrice,
            BigDecimal maxPrice
    );

}
