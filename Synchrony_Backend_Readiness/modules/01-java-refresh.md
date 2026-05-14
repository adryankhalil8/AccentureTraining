# Module 01: Java Refresh

## Goal

Get comfortable reading and writing plain Java again.

## Concepts

- classes, objects, constructors
- methods and return types
- access modifiers: public, private, protected
- static
- packages and imports
- primitive vs reference types
- String, LocalDateTime, Optional

## Concept Lesson

A Java class is a blueprint for objects. Backend projects use classes to model requests, responses, services, entities, and configuration. Your first goal is to read a class and understand what data it owns and what behavior it exposes.

## Coding Exercise

Build a `CustomerAccount` class with:

- fields: id, email, status, balance
- methods: activate, deactivate, deposit, withdraw
- validation: deposits must be positive, withdrawals cannot overdraft

## Debugging Drill

Fix broken code that has:

- a null pointer issue
- string comparison using `==` instead of `.equals`
- a method returning the wrong type

## Mini Quiz

1. What is the difference between a class and an object?
2. Why should fields usually be private?
3. When would you use BigDecimal instead of double?
4. What does static mean?
5. What does Optional help prevent?

## Reflection

Explain in 5 sentences: How does a Java object represent a real-world concept?

## Percipio Search Terms

- Java fundamentals
- Java object oriented programming
- Java classes and objects
- Java collections basics

## Codex Prompt

```text
Create 5 Java OOP practice exercises for me. I am rusty with Java and want exercises involving classes, constructors, private fields, getters, methods, and simple validation. Give me one exercise at a time and review my answer before moving on.
```
