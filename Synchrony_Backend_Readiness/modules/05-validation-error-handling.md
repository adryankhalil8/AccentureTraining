# Module 05: Validation and Error Handling

## Goal

Know how bad input is handled professionally.

## Concepts

- Valid
- NotBlank
- Email
- Size
- ControllerAdvice
- ExceptionHandler
- validation error response shape
- frontend error display

## Concept Lesson

Validation catches bad input before it reaches business logic. Exception handlers turn Java exceptions into consistent API responses the frontend can understand.

## Coding Exercise

Add validation to the Ticket API:

- title required
- description max 500 chars
- status must be valid
- requester email must be valid

Return validation errors like:

```json
{
  "status": 400,
  "errors": {
    "title": "Title is required"
  }
}
```

## Debugging Drill

Fix:

- validation annotations not firing
- missing Valid
- frontend showing object Object instead of the error message
- backend leaking stack trace details

## Mini Quiz

1. What does Valid do?
2. Why use a global exception handler?
3. What is the difference between validation errors and business rule errors?
4. Why should API errors have a consistent shape?
5. What should the frontend show to the user?

## Reflection

Explain: Why is good error handling part of user experience?

## Percipio Search Terms

- Spring Boot validation
- Spring Boot exception handling
- ControllerAdvice
- Bean validation Java

## Codex Prompt

```text
Give me a Spring Boot validation and exception-handling drill. Include request DTO validation, a GlobalExceptionHandler, and frontend-style error messages. Quiz me after.
```
