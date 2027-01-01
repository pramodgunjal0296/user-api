
package com.pramod.user_api.repositories;

import com.pramod.user_api.entities.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.Predicate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductCriteriaRepositoryImpl
        implements ProductCriteriaRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Product> findProductsByCriteria(
            String name,
            BigDecimal minPrice,
            BigDecimal maxPrice) {

        var cb = entityManager.getCriteriaBuilder();

        var query = cb.createQuery(Product.class);
        var root = query.from(Product.class);

        List<Predicate> predicates = new ArrayList<>();

        if (name != null && !name.isBlank()) {
            predicates.add(
                    cb.like(
                            cb.lower(root.get("name")),
                            "%" + name.toLowerCase() + "%"
                    )
            );
        }

        if (minPrice != null) {
            predicates.add(
                    cb.greaterThanOrEqualTo(
                            root.get("price"), minPrice
                    )
            );
        }

        if (maxPrice != null) {
            predicates.add(
                    cb.lessThanOrEqualTo(
                            root.get("price"), maxPrice
                    )
            );
        }

        query.where(predicates.toArray(new Predicate[0]));

        return entityManager.createQuery(query).getResultList();
    }
}
