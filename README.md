# A06: SQL (PostgreSQL) vs NoSQL (MongoDB) — Live Benchmark & Catalogue Demo

A full-stack demonstration comparing relational (**PostgreSQL / Supabase**) and document-oriented (**MongoDB Atlas**) databases using a flexible **Product Catalogue** use case. Built for the Vistula University A06 project (Advanced Track).

## Authors & Individual Contributions
- **Matin Valiyev (Student ID: `73991`)** — System architecture, Spring Boot (PostgreSQL + MongoDB) backend implementation, interactive benchmark frontend, live cloud testing, speaker notes, and full video recording/editing.
- **Subhan Farajli (Student ID: `73592`)** — Theoretical research, relational vs. document schema analysis, presentation slides preparation, documentation, and benchmark verification.

## Links to All Materials
1. **GitHub Repository:** https://github.com/metin73991/presentation-a06-sql-vs-nosql
2. **YouTube Recording (120+ min):** https://youtu.be/m6XGSBZHUQE
3. **PowerPoint Presentation (`.pptx` with Speaker Notes):** https://github.com/metin73991/presentation-a06-sql-vs-nosql/blob/main/SQL%20vs%20NoSQL%20%E2%80%94%20Project%20A06%20Presentation.pptx

## Contents
1. **Part 1 — Theoretical & Architectural Comparison (`00:00`):** Relational vs. document data models, normalization (3NF / Entity-Attribute-Value) vs. embedded BSON documents, ACID vs. BASE properties, indexing, scaling strategies, and workload selection criteria.
2. **Part 2 — Live Code Walkthrough & Cloud Benchmark (`55:00`):** Spring Boot 4.2.0 dual-persistence REST API (`examples/backend`), single-page diagnostic dashboard (`examples/frontend/index.html`), live Supabase (PostgreSQL 17) and MongoDB Atlas inspection, and latency/throughput benchmarks.

## Architecture & Schema Comparison
- **SQL (PostgreSQL via Spring Data JPA):** Uses a normalized two-table relational schema (`products` + `product_attributes`) linked by a foreign key (`@OneToMany` / `@ManyToOne`), requiring `JOIN` operations to assemble product specifications.
- **NoSQL (MongoDB via Spring Data MongoDB):** Uses a single `products` collection where varying product specifications (e.g., RAM/CPU for laptops, Author/Pages for books) are embedded directly as native JSON/BSON key-value pairs—no joins or schema migrations required.

## Tech Stack
- **Backend:** Java 21, Spring Boot 4.2.0, Maven
- **Databases:** Supabase (PostgreSQL 17) & MongoDB Atlas
- **Frontend:** Vanilla HTML5, CSS3, JavaScript (zero-dependency single-page dashboard)

## Repository Structure
```text
presentation-a06-sql-vs-nosql/
├── examples/
│   ├── backend/          # Spring Boot REST API & live benchmark engine
│   └── frontend/
│       └── index.html    # Interactive SQL vs NoSQL benchmark dashboard
├── SQL vs NoSQL — Project A06 Presentation.pptx
└── README.md
