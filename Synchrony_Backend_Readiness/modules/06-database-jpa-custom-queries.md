# Module 06: Database, JPA, and Custom Queries

## Goal

Understand how Spring Boot persists data.

## Concepts

- entity classes
- primary keys
- foreign keys
- repositories
- JpaRepository
- custom finder methods
- one-to-many and many-to-one relationships
- Flyway migrations
- local database

## Concept Lesson

JPA maps Java objects to database rows. Repositories give you simple CRUD methods and custom finder methods. Migrations keep schema changes repeatable across environments.

## Coding Exercise

Add persistence to the Ticket API with:

- users
- tickets
- comments

Repository methods:

```java
findByStatus(...)
findByRequesterEmailIgnoreCase(...)
findAllByOrderByCreatedAtDesc()
```

## Debugging Drill

Fix:

- missing Entity annotation
- bad column name
- lazy loading issue
- repository method name typo
- foreign key constraint failure

## Mini Quiz

1. What is an entity?
2. What is a repository?
3. What is a migration?
4. Why use Flyway?
5. What is a foreign key?

## Reflection

Explain: How does a Java object become a database row?

## Percipio Search Terms

- Spring Data JPA
- JPA entities
- Hibernate basics
- Flyway database migrations
- SQL joins basics

## Codex Prompt

```text
Create a JPA practice project for me with three entities and relationships. Make me explain the entity, repository, service, and migration pieces before moving on.
```
