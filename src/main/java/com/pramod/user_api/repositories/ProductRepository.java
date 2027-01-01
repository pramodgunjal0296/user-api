
package com.pramod.user_api.repositories;

import com.pramod.user_api.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends
        JpaRepository<Product, Byte>,
        ProductCriteriaRepository,
        JpaSpecificationExecutor<Product> {

    @EntityGraph(attributePaths = "category")
    List<Product> findByCategoryId(Byte categoryId);

    @Query("SELECT p FROM Product p LEFT JOIN FETCH p.category")
    List<Product> findAllWithCategory();

    @Modifying
    @Query("""
        UPDATE Product p
        SET p.price = :newPrice
        WHERE p.category.id = :categoryId
        """)
    void updatePriceByCategory(
            @Param("newPrice") BigDecimal newPrice,
            @Param("categoryId") Byte categoryId
    );


}
