# A06: SQL (PostgreSQL) vs NoSQL (MongoDB) — Live Benchmark & Catalogue Demo

A full-stack demonstration comparing relational (**PostgreSQL / Supabase**) and document-oriented (**MongoDB Atlas**) databases using a flexible **Product Catalogue** use case. Built for the Vistula University A06 project.

## Architecture & Schema Comparison

* **SQL (PostgreSQL via Spring Data JPA):** Uses a normalized two-table relational schema (`products` + `product_attributes`) linked by a foreign key (`@OneToMany` / `@ManyToOne`), requiring `JOIN` operations to assemble product specifications.
* **NoSQL (MongoDB via Spring Data MongoDB):** Uses a single `products` collection where varying product specifications (e.g., RAM/CPU for laptops, Author/Pages for books) are embedded directly as native JSON key-value pairs—no joins or schema migrations required.

## Tech Stack

* **Backend:** Java 21, Spring Boot 4.2.0, Maven
* **Databases:** Supabase (PostgreSQL 17) & MongoDB Atlas
* **Frontend:** Vanilla HTML5, CSS3, JavaScript (zero-dependency single-page dashboard)

## Repository Structure

```text
presentation-a06-sql-vs-nosql/
├── examples/
│   ├── backend/          # Spring Boot REST API & live benchmark engine
│   └── frontend/
│       └── index.html    # Interactive SQL vs NoSQL benchmark dashboard
└── README.md
```

## REST API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/sql/products` | Fetch all products from PostgreSQL |
| `POST` | `/api/sql/products` | Insert a custom product into PostgreSQL |
| `GET` | `/api/nosql/products` | Fetch all products from MongoDB |
| `POST` | `/api/nosql/products` | Insert a custom product into MongoDB |
| `POST` | `/api/benchmark/insert?count=25` | Batch-insert products into both DBs and compare latency (ms) |
| `GET` | `/api/benchmark/read` | Read all records from both DBs and compare latency (ms) |
| `DELETE` | `/api/benchmark/clear` | Clear all records from both PostgreSQL and MongoDB |

## How to Run Locally

1. **Configure database credentials:**
   Create `examples/backend/src/main/resources/application-local.properties` (this file is excluded by `.gitignore` to keep credentials private):
   ```properties
   spring.datasource.url=YOUR_POSTGRESQL_JDBC_URL
   spring.mongodb.uri=YOUR_MONGODB_ATLAS_URI
   ```
2. **Start the backend:**
   Open `examples/backend` in IntelliJ IDEA (using **Java 21** and **Bundled Maven 3**) and run `A06CatalogueApplication.java`. The API will start on `http://localhost:8080`.
3. **Open the live dashboard:**
   Open `examples/frontend/index.html` in any web browser. Once the top-right status pill shows **Backend Online (localhost:8080)**, run live insert/read benchmarks or add custom products to inspect both data structures side-by-side.
