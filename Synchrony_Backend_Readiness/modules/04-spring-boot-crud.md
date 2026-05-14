# Module 04: Spring Boot CRUD

## Goal

Build the standard backend flow used in most apprentice projects.

## Concepts

- RestController
- RequestMapping
- GetMapping, PostMapping, PatchMapping, DeleteMapping
- DTO request and response classes
- service layer
- repository layer
- dependency injection
- ResponseEntity

## Concept Lesson

A typical Spring Boot API has a controller for HTTP, a service for business logic, and a repository for persistence. This separation makes code easier to test, change, and explain.

## Coding Exercise

Build a `Ticket` API:

- GET /api/tickets
- POST /api/tickets
- GET /api/tickets/{id}
- PATCH /api/tickets/{id}
- DELETE /api/tickets/{id}

Fields: id, title, description, status, createdAt.

## Debugging Drill

Fix:

- controller calling repository directly
- missing RequestBody
- wrong path variable name
- service returning entity when response DTO is expected

## Mini Quiz

1. What does a controller do?
2. What does a service do?
3. What does a repository do?
4. Why use request and response DTOs?
5. What is dependency injection?

## Reflection

Say this out loud: Controller receives the HTTP request, service applies business rules, repository talks to the database.

## Percipio Search Terms

- Spring Boot REST API
- Spring Boot CRUD
- Spring Boot dependency injection
- Spring Boot controller service repository

## Codex Prompt

```text
Help me build a Spring Boot CRUD API from scratch using controller, service, repository, entity, request DTO, and response DTO. Explain every file and then give me one bug to fix.
```
