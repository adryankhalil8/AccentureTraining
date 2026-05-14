# Module 02: OOP, Collections, and Service Logic

## Goal

Understand the kind of Java used inside backend services.

## Concepts

- inheritance vs composition
- interfaces
- enums
- lists, maps, sets
- streams
- filtering and mapping data
- business rules in service classes

## Concept Lesson

Most backend work is service-layer work. A service class receives input, checks rules, loads data, changes state, and returns a result. Collections and enums show up constantly because services often filter records by status or type.

## Coding Exercise

Create a plain Java `LeadService` with:

- a List of leads
- find lead by email
- filter leads by status
- allow registration only if status is BOOKED or CLOSED

## Debugging Drill

Fix a service method that:

- throws an error when the list is empty
- allows the wrong lead status
- matches email case-sensitively by mistake

## Mini Quiz

1. Why are enums useful for statuses?
2. What is the difference between List and Set?
3. What does stream filter do?
4. Why should business rules live in a service class?
5. What is composition?

## Reflection

Explain out loud: A client can only register if their email belongs to a booked or closed lead.

## Percipio Search Terms

- Java collections
- Java streams
- Java interfaces
- Java enums

## Codex Prompt

```text
Act as a Java mentor. Give me a service-layer coding drill using List, Map, enum statuses, and business validation. Include one intentional bug for me to debug.
```
