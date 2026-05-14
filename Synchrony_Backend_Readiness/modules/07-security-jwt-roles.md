# Module 07: Security, JWT, and Roles

## Goal

Understand authentication and authorization enough to contribute.

## Concepts

- authentication vs authorization
- JWT access token
- refresh token
- Authorization Bearer header
- password hashing
- Spring Security filter chain
- role-based access control
- USER vs ADMIN
- 401 vs 403

## Concept Lesson

Authentication proves who the user is. Authorization decides what that user can access. JWT lets the frontend send proof of login with each request.

## Coding Exercise

Add security to the Ticket API.

Roles:

- USER
- ADMIN

Rules:

- public: register and login
- USER: create ticket and view own tickets
- ADMIN: view all tickets, update status, delete tickets

## Debugging Drill

Fix:

- token missing from request
- user gets 403
- expired token causes 401
- endpoint accidentally public
- frontend route allows access but backend blocks it

## Mini Quiz

1. What is authentication?
2. What is authorization?
3. What does JWT contain?
4. Why hash passwords?
5. What is the difference between frontend route protection and backend API protection?

## Reflection

Explain: The frontend protects navigation, but the backend protects data.

## Percipio Search Terms

- Spring Security basics
- JWT authentication
- role based access control
- OAuth JWT fundamentals

## Codex Prompt

```text
Teach me JWT and role-based access control in Spring Boot using USER and ADMIN roles. Use simple request examples and ask me interview-style questions after each concept.
```
