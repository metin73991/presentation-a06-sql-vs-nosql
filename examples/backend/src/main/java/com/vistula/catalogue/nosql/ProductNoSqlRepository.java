package com.vistula.catalogue.nosql;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ProductNoSqlRepository extends MongoRepository<ProductNoSql, String> {
    List<ProductNoSql> findByCategoryIgnoreCase(String category);
}