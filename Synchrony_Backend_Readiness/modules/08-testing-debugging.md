# Module 08: Testing and Debugging

## Goal

Become useful on a team by proving code works.

## Concepts

- unit tests
- integration tests
- controller tests
- service tests
- mocking
- test database
- reading stack traces
- debugging with logs

## Concept Lesson

Tests are executable proof. They tell you whether a change broke expected behavior and help you debug faster.

## Coding Exercise

Write tests for:

- service business rules
- controller success response
- validation failure
- unauthorized request
- repository query

## Debugging Drill

Given a failing test:

1. read the failure
2. identify expected vs actual
3. fix the code
4. rerun the test

## Mini Quiz

1. What is a unit test?
2. What is an integration test?
3. Why test service logic?
4. What does mocking do?
5. What should you do first when a test fails?

## Reflection

Explain: How do tests give confidence before pushing code?

## Percipio Search Terms

- JUnit 5
- Mockito
- Spring Boot testing
- MockMvc
- unit testing Java

## Codex Prompt

```text
Give me a debugging drill with a failing Spring Boot test. Show me the error output first, make me reason about it, then reveal the fix.
```
