# Priority Broadcast Module

Technical test implementation using **Spring Boot + JSF (PrimeFaces)** to simulate a priority broadcast system with asynchronous processing and real-time progress updates.

---

## Overview

This module allows users to:

* Select a list of customers
* Trigger a **priority broadcast**
* Execute message delivery **asynchronously**
* Monitor **real-time progress** without full page refresh

The system simulates an external messaging API (e.g., WhatsApp) with latency and failure scenarios.

---

## Tech Stack

* Java 17+
* Spring Boot
* JSF (Jakarta Faces)
* PrimeFaces
* JoinFaces
* Maven

---

## Features

### 1. Customer List

* Displays **10 mock customers**
* Fields:

    * Name
    * Phone Number
    * Message Status

### 2. Start Priority Broadcast

* Triggered via **AJAX**
* No full page reload

### 3. Real-time Progress

* Progress bar updated every second using PrimeFaces polling
* Status updated per customer:

    * Pending
    * Success
    * Failed

### 4. Mock External API

Simulates external messaging service:

* Random delay: **1–2 seconds**
* Failure rate: **10%**

---

## Architecture

### Layer Separation

```
UI (JSF / PrimeFaces)
        ↓
View Bean (@ViewScoped)
        ↓
Broadcast Service (@Async)
        ↓
Mock Integration Service
```

| Layer           | Responsibility                     |
| --------------- | ---------------------------------- |
| JSF Page        | UI rendering and AJAX interaction  |
| ViewScoped Bean | UI state management                |
| Service         | Business logic and async execution |
| Integration     | External API simulation            |

---

## Asynchronous Processing

The broadcast runs in a background thread using:

* `@EnableAsync`
* `@Async`
* `ThreadPoolTaskExecutor`
* `CompletableFuture`

This ensures:

* UI thread is **not blocked**
* Multiple broadcasts can be processed concurrently
* Controlled thread usage

Thread safety is handled using:

* `AtomicInteger` (progress tracking)
* `AtomicBoolean` (running state)

---

## State Management

Scope used: **@ViewScoped**

Reason:

* State is isolated per browser tab
* Suitable for long-running UI interaction
* Prevents cross-user/session interference

---

## PrimeFaces Lifecycle

Key attributes used:

| Component                      | Purpose                     |
| ------------------------------ | --------------------------- |
| `process="@this"`              | Only process button request |
| `update="table progressPanel"` | Partial page update         |
| `p:poll`                       | Real-time progress refresh  |
| AJAX                           | Prevent full page reload    |

---

## Project Structure

```
src
 └─ main
     ├─ java
     │   ├─ config
     │   │    AsyncConfig.java
     │   ├─ model
     │   │    Customer.java
     │   ├─ service
     │   │    BroadcastService.java
     │   │    MockMessagingService.java
     │   └─ bean
     │        BroadcastBean.java
     │
     └─ resources
         └─ META-INF/resources
              broadcast.xhtml
```

---

## How to Run

### 1. Clone repository

```
git clone <repo-url>
cd broadcast-module
```

### 2. Run application

```
mvn spring-boot:run
```

### 3. Open browser

```
http://localhost:8080/broadcast.xhtml
```

---

## Challenge Answers

### 1. Why this async model?

`@Async + ThreadPoolTaskExecutor` was chosen because:

* Native Spring integration
* Configurable concurrency
* Clean separation of UI and background processing
* Better resource control compared to manual threads
* Scalable for moderate workloads

---

### 2. If there are 50,000 recipients

Required improvements:

**Processing**

* Batch processing (e.g., 100–500 per batch)

**Architecture**

* Message queue (RabbitMQ / Kafka)
* Worker-based processing

**State**

* Persist progress in database

**UI**

* Replace polling with WebSocket or Server-Sent Events

---

### 3. Handling Rate Limit

Recommended strategies:

* Retry with exponential backoff
* Circuit breaker (Resilience4j)
* Dead Letter Queue for failed messages
* Idempotency key to avoid duplicate sending

---

## Scalability Considerations

Current implementation is suitable for:

* Small to medium batch processing
* Demonstration of async UI interaction

For production-scale broadcast:

* Queue-based architecture
* Distributed workers
* Externalized state storage
* Rate limiting and retry policies

---

## Evaluation Alignment

This implementation demonstrates:

* Correct PrimeFaces lifecycle usage
* Non-blocking UI with async backend
* Thread-safe state updates
* Clean separation of concerns
* Configurable concurrency model

---

## Possible Improvements

* WebSocket-based real-time updates
* Customer selection (checkbox)
* Broadcast history
* Database persistence
* Retry dashboard
* Metrics and monitoring


