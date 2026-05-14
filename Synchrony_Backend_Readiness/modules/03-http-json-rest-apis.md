# Module 03: HTTP, JSON, and REST APIs

## Goal

Understand what happens when a frontend talks to a backend.

## Concepts

- HTTP request and response
- status codes: 200, 201, 204, 400, 401, 403, 404, 500
- JSON request bodies
- REST verbs: GET, POST, PUT, PATCH, DELETE
- path parameters
- query parameters
- headers

## Concept Lesson

An API is a contract. The frontend sends a request to a URL with a method, headers, and sometimes JSON. The backend responds with a status code and often JSON data or an error message.

## Coding Exercise

Design notes for a Lead API:

- GET /api/leads
- POST /api/leads
- PATCH /api/leads/{id}
- DELETE /api/leads/{id}

For each endpoint, define purpose, request body, response body, and possible errors.

## Debugging Drill

Given this response, explain what happened:

```json
{
  "status": 400,
  "error": "Email is required"
}
```

## Mini Quiz

1. What is the difference between 401 and 403?
2. When should an API return 201?
3. What is a JSON body?
4. What is a bearer token?
5. What is the difference between path params and query params?

## Reflection

Explain: What happens from button click to backend response?

## Percipio Search Terms

- REST API fundamentals
- HTTP status codes
- JSON basics
- API design fundamentals

## Codex Prompt

```text
Teach me HTTP and REST like I am preparing for a backend apprenticeship. Use simple examples with status codes, JSON, headers, path parameters, and query parameters. Then quiz me.
```
