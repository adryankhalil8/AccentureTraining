# Module 09: Microservices and AWS Concepts

## Goal

Discuss modern backend systems without needing to deploy yet.

## Concepts

Microservices:

- service boundaries
- REST communication
- service-to-service calls
- API gateway
- retries and timeouts
- logging and monitoring
- why microservices can be hard

AWS:

- EC2
- S3
- RDS
- IAM
- CloudWatch
- load balancer
- environment variables and secrets

## Concept Lesson

Local development is one app on your machine. Production systems need hosting, networking, secrets, logs, monitoring, databases, and reliability decisions.

## Coding Exercise

Draw and explain:

```text
React frontend -> API backend -> database -> logging/monitoring
```

Identify where auth, database access, and error handling happen.

## Debugging Drill

Scenario: The frontend says login failed, but backend logs show database connection refused. Explain what you would check first.

## Mini Quiz

1. What is a microservice?
2. What is an API gateway?
3. What is RDS?
4. What is IAM?
5. Why should secrets not be committed?

## Reflection

Explain: What changes when an app moves from local development to cloud hosting?

## Percipio Search Terms

- microservices fundamentals
- cloud computing basics
- AWS fundamentals
- AWS RDS
- AWS IAM
- monitoring and logging basics

## Codex Prompt

```text
Explain microservices and AWS concepts for a Java backend apprentice. Keep it practical and interview-friendly. Give me scenarios and ask me what I would check first.
```
