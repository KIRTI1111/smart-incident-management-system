# Smart Incident Management System

## Project Objective

Build a Java-based incident management application that simulates
real-world production support operations.

## Technology Stack

- Java 21
- Maven
- Java Collections Framework
- Java Streams and Lambda Expressions
- Modern Java features
- Object-Oriented Programming
- SOLID Principles
- Repository Design Pattern
- Strategy Design Pattern
- Multithreading and Concurrency
- SLF4J and Logback
- JUnit 5
- Git and GitHub

## Estimated Duration

9 study days | 1.5–2 hours per day

## Day 0 - Project Setup

- [x] Create Maven project
- [x] Configure Java 21
- [x] Understand pom.xml
- [x] Verify Maven compilation
- [x] Create package structure
- [x] Create roadmap.md
- [x] Create PROGRESS.md
- [x] Configure .gitignore
- [x] Initialise Git repository

## Day 1 - Incident Creation and Validation

### Concepts

- Classes and Objects
- Constructors
- Encapsulation
- Access Modifiers
- Final Keyword
- Enums
- LocalDateTime
- toString()

### Implementation

- [x] Create Priority enum
- [x] Create IncidentStatus enum
- [x] Create Incident model
- [x] Generate incident IDs
- [x] Implement constructor validation
- [x] Set default status and creation timestamp
- [x] Create sample incidents in Main.java
- [x] Create separate IncidentValidator utility class
- [x] Override toString()
- [x] Handle invalid incidents using try-catch

## Day 2 - Incident Storage and Retrieval

### Concepts

- Collections Framework
- ArrayList
- HashMap and internal working
- Generics
- Interfaces
- Repository Pattern
- Time Complexity

### Implementation

- [ ] Create IncidentRepository interface
- [ ] Create InMemoryIncidentRepository
- [ ] Store incidents in HashMap
- [ ] Retrieve incidents by ID
- [ ] Retrieve all incidents
- [ ] Prevent duplicate incident IDs

## Day 3 - Incident Lifecycle Management

### Concepts

- Exception Hierarchy
- Checked and Unchecked Exceptions
- Custom Exceptions
- Try-Catch
- Throw and Throws
- Switch Expressions

### Implementation

- [ ] Create IncidentService
- [ ] Create IncidentNotFoundException
- [ ] Create InvalidStatusTransitionException
- [ ] Implement status transitions
- [ ] Resolve incidents
- [ ] Reopen incidents
- [ ] Handle invalid operations

## Day 4 - Searching, Filtering and Sorting

### Concepts

- Functional Interfaces
- Lambda Expressions
- Streams API
- Predicate
- Comparator
- Method References
- Optional
- Intermediate and Terminal Operations

### Implementation

- [ ] Search incidents by keyword
- [ ] Filter incidents by priority
- [ ] Find unresolved incidents
- [ ] Sort by priority
- [ ] Sort by creation date
- [ ] Handle missing incidents using Optional

## Day 5 - Duplicate Incident Detection

### Concepts

- HashSet
- Hashing
- equals() and hashCode()
- Object Identity vs Equality
- Immutability
- Java Records

### Implementation

- [ ] Create IncidentKey record
- [ ] Identify duplicates using service and error code
- [ ] Prevent duplicate active incidents
- [ ] Allow new incidents after resolution
- [ ] Track repeated reports

## Day 6 - Concurrent Incident Registration

### Concepts

- Multithreading
- Race Conditions
- Thread Safety
- ConcurrentHashMap
- Atomic Operations
- putIfAbsent()
- AtomicInteger

### Implementation

- [ ] Simulate simultaneous incident registration
- [ ] Understand race conditions
- [ ] Implement thread-safe ID generation
- [ ] Prevent concurrent duplicate registration
- [ ] Verify thread-safe behaviour

## Day 7 - Automatic Engineer Assignment

### Concepts

- Abstraction
- Polymorphism
- Constructor Dependency Injection
- Loose Coupling
- SOLID Principles
- Strategy Design Pattern

### Implementation

- [ ] Create Engineer model
- [ ] Create AssignmentStrategy interface
- [ ] Implement LeastLoadedAssignmentStrategy
- [ ] Filter available engineers
- [ ] Assign incidents automatically
- [ ] Handle unavailable engineers

## Day 8 - SLA Management and Reporting

### Concepts

- Java Date and Time API
- Duration
- Collectors
- groupingBy()
- counting()
- averagingDouble()

### Implementation

- [ ] Define SLA rules by priority
- [ ] Identify SLA breaches
- [ ] Calculate resolution time
- [ ] Generate priority-wise reports
- [ ] Generate engineer workload reports
- [ ] Calculate average resolution time
- [ ] Identify frequently reported issues

## Day 9 - Integration and Project Completion

### Concepts

- Logging
- SLF4J and Logback
- JUnit 5
- Code Refactoring
- Maven Build Lifecycle
- Git and GitHub

### Implementation

- [ ] Create interactive console menu
- [ ] Integrate all features
- [ ] Configure logging
- [ ] Write selected JUnit tests
- [ ] Perform end-to-end testing
- [ ] Complete README.md
- [ ] Push completed project to GitHub
- [ ] Final project demonstration
- [ ] Prepare project-related interview questions

## Daily Learning Rules

- Maximum 10 minutes of previous session revision.
- Understand the business requirement first.
- Attempt implementation independently.
- Learn concepts through practical implementation.
- Update progress after every session.
- Commit completed work to Git.
- Avoid unnecessary scope expansion.
- Resume from the last unfinished task after a break.
