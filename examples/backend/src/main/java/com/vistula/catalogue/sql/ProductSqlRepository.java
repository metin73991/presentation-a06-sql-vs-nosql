package com.vistula.catalogue.sql;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductSqlRepository extends JpaRepository<ProductSql, Long> {
    List<ProductSql> findByCategoryIgnoreCase(String category);
}