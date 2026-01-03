package com.ra.repository;

import com.ra.model.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product,Long> {
    boolean existsProductByProductName(String productName);
    @Query("select p from Product p where p.productName like concat('%',:search,'%') ")
    Page<Product> findAllBySearch(@Param("search") String search, Pageable pageable);
    @Query("select p from Product p where (:search is null or p.productName like concat('%',:search,'%') )")
    Page<Product> findAllAndSearchName(@Param("search") String search, Pageable pageable);
}
