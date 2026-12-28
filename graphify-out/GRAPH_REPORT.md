# Graph Report - library  (2026-12-25)

## Corpus Check
- Corpus is ~2,234 words - fits in a single context window. You may not need a graph.

## Summary
- 125 nodes · 240 edges · 10 communities (3 shown, 7 thin omitted)
- Extraction: 89% EXTRACTED · 11% INFERRED · 0% AMBIGUOUS · INFERRED: 27 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- Member Module
- Controllers and Book DTOs
- Book Entity and Repository
- Exceptions and Error Handling
- Application Test
- Application Startup
- Maven Project

## God Nodes (most connected - your core abstractions)
1. `Book` - 19 edges
2. `Member` - 12 edges
3. `BookRepository` - 9 edges
4. `BookService` - 9 edges
5. `BookResponse` - 9 edges
6. `BookController` - 8 edges
7. `MemberRepository` - 8 edges
8. `MemberService` - 8 edges
9. `BusinessException` - 7 edges
10. `NotFoundException` - 7 edges

## Surprising Connections (you probably didn't know these)
- `BookService` --references--> `BookRepository`  [EXTRACTED]
  src/main/java/com/example/library/book/BookService.java → src/main/java/com/example/library/book/BookRepository.java
- `MemberController` --references--> `MemberService`  [EXTRACTED]
  src/main/java/com/example/library/member/MemberController.java → src/main/java/com/example/library/member/MemberService.java
- `BookRepository` --references--> `Book`  [EXTRACTED]
  src/main/java/com/example/library/book/BookRepository.java → src/main/java/com/example/library/book/Book.java
- `BookController` --references--> `BookService`  [EXTRACTED]
  src/main/java/com/example/library/book/BookController.java → src/main/java/com/example/library/book/BookService.java
- `MemberRepository` --references--> `Member`  [EXTRACTED]
  src/main/java/com/example/library/member/MemberRepository.java → src/main/java/com/example/library/member/Member.java

## Import Cycles
- None detected.

## Communities (10 total, 7 thin omitted)

### Community 0 - "Member Module"
Cohesion: 0.16
Nodes (5): MemberCreateRequest, MemberResponse, Member, MemberRepository, MemberService

### Community 1 - "Controllers and Book DTOs"
Cohesion: 0.17
Nodes (5): BookController, BookService, BookResponse, CreateBookRequest, MemberController

### Community 3 - "Exceptions and Error Handling"
Cohesion: 0.15
Nodes (3): BusinessException, GlobalException, NotFoundException

## Knowledge Gaps
- **1 isolated node(s):** `com.example:library`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 21 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **7 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Book` connect `Book Entity and Repository` to `JPA and Validation Imports`?**
  _High betweenness centrality (0.164) - this node is a cross-community bridge._
- **What connects `com.example:library` to the rest of the system?**
  _1 weakly-connected nodes found - possible missing edges._
- **Why does `Member` connect `Member Module` to `JPA and Validation Imports`?**
  _High betweenness centrality (0.095) - this node is a cross-community bridge._
- **Why does `BusinessException` connect `Exceptions and Error Handling` to `Member Module`, `Book Entity and Repository`?**
  _High betweenness centrality (0.086) - this node is a cross-community bridge._