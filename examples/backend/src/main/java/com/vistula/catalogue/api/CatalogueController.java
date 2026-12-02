package com.vistula.catalogue.api;

import com.vistula.catalogue.nosql.ProductNoSql;
import com.vistula.catalogue.nosql.ProductNoSqlRepository;
import com.vistula.catalogue.sql.ProductSql;
import com.vistula.catalogue.sql.ProductSqlRepository;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CatalogueController {

    private final ProductSqlRepository sqlRepo;
    private final ProductNoSqlRepository noSqlRepo;

    public CatalogueController(ProductSqlRepository sqlRepo, ProductNoSqlRepository noSqlRepo) {
        this.sqlRepo = sqlRepo;
        this.noSqlRepo = noSqlRepo;
    }

    // --- SQL ENDPOINTS (PostgreSQL / Supabase) ---

    @GetMapping("/sql/products")
    public List<ProductSql> getAllSql() {
        return sqlRepo.findAll();
    }

    @PostMapping("/sql/products")
    public ProductSql createSql(@RequestBody ProductRequest req) {
        ProductSql product = new ProductSql(req.getName(), req.getCategory(), req.getPrice());
        if (req.getAttributes() != null) {
            req.getAttributes().forEach((k, v) -> product.addAttribute(k, String.valueOf(v)));
        }
        return sqlRepo.save(product);
    }

    // --- NoSQL ENDPOINTS (MongoDB Atlas) ---

    @GetMapping("/nosql/products")
    public List<ProductNoSql> getAllNoSql() {
        return noSqlRepo.findAll();
    }

    @PostMapping("/nosql/products")
    public ProductNoSql createNoSql(@RequestBody ProductRequest req) {
        ProductNoSql product = new ProductNoSql(req.getName(), req.getCategory(), req.getPrice(), req.getAttributes());
        return noSqlRepo.save(product);
    }

    // --- LIVE BENCHMARK ENDPOINTS (SQL vs NoSQL) ---

    @PostMapping("/benchmark/insert")
    public Map<String, Object> benchmarkInsert(@RequestParam(defaultValue = "25") int count) {
        List<ProductSql> sqlBatch = new ArrayList<>();
        List<ProductNoSql> noSqlBatch = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            String name = "Demo Product #" + i;
            String category = (i % 2 == 0) ? "Laptop" : "Book";
            double price = 50.0 + i * 10;

            ProductSql sqlItem = new ProductSql(name, category, price);
            Map<String, Object> attrs = new HashMap<>();

            if (category.equals("Laptop")) {
                sqlItem.addAttribute("ram", "16GB");
                sqlItem.addAttribute("cpu", "Intel i7");
                sqlItem.addAttribute("storage", "512GB SSD");
                attrs.put("ram", "16GB");
                attrs.put("cpu", "Intel i7");
                attrs.put("storage", "512GB SSD");
            } else {
                sqlItem.addAttribute("author", "Author " + i);
                sqlItem.addAttribute("pages", String.valueOf(200 + i));
                attrs.put("author", "Author " + i);
                attrs.put("pages", 200 + i);
            }

            sqlBatch.add(sqlItem);
            noSqlBatch.add(new ProductNoSql(name, category, price, attrs));
        }

        long sqlStart = System.currentTimeMillis();
        sqlRepo.saveAll(sqlBatch);
        long sqlMs = System.currentTimeMillis() - sqlStart;

        long noSqlStart = System.currentTimeMillis();
        noSqlRepo.saveAll(noSqlBatch);
        long noSqlMs = System.currentTimeMillis() - noSqlStart;

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("operation", "INSERT");
        result.put("recordsInserted", count);
        result.put("sqlTimeMs", sqlMs);
        result.put("nosqlTimeMs", noSqlMs);
        result.put("faster", sqlMs < noSqlMs ? "SQL (PostgreSQL)" : "NoSQL (MongoDB)");
        return result;
    }

    @GetMapping("/benchmark/read")
    public Map<String, Object> benchmarkRead() {
        long sqlStart = System.currentTimeMillis();
        List<ProductSql> sqlList = sqlRepo.findAll();
        long sqlMs = System.currentTimeMillis() - sqlStart;

        long noSqlStart = System.currentTimeMillis();
        List<ProductNoSql> noSqlList = noSqlRepo.findAll();
        long noSqlMs = System.currentTimeMillis() - noSqlStart;

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("operation", "READ_ALL");
        result.put("sqlCount", sqlList.size());
        result.put("nosqlCount", noSqlList.size());
        result.put("sqlTimeMs", sqlMs);
        result.put("nosqlTimeMs", noSqlMs);
        result.put("faster", sqlMs < noSqlMs ? "SQL (PostgreSQL)" : "NoSQL (MongoDB)");
        return result;
    }

    @DeleteMapping("/benchmark/clear")
    public Map<String, String> clearAll() {
        sqlRepo.deleteAll();
        noSqlRepo.deleteAll();
        return Map.of("status", "Cleared both PostgreSQL and MongoDB");
    }
}