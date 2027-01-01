# Smart Incident Management System - Progress Tracker

## Current Status

- Completed Days 1, 2 and 3A
- Next session is Day 3B, incident status transitions

## Day 3A - 1 January 2027

### Custom exceptions

- Added `IncidentNotFoundException` to report a missing incident by ID.
- Added `InvalidStatusTransitionException` with the current and requested `IncidentStatus` values.
- Compiled all main Java sources with `javac --release 21`.

### Revision notes

- Java requires callers to catch or declare checked exceptions. Both new exceptions extend `RuntimeException`, so they can propagate without a `throws` declaration.
- The constructor passes the message to its parent with `super(message)`. A handler can retrieve it with `getMessage()`.

### Next session

Match the exception's numeric ID parameter to the repository's string IDs such as `INC-101`. Then implement `IncidentService` and use a switch expression to validate resolve and reopen operations. Practise `throw`, `throws` and `try-catch` with invalid operations.

## Day 2 - 31 December 2026

### Incident storage and retrieval

- Added getIncidentId() and defined save(), findById() and findAll() in IncidentRepository.
- Implemented InMemoryIncidentRepository with a HashMap keyed by incident ID.
- Rejected null incidents and used putIfAbsent() to preserve existing entries.
- Returned a separate ArrayList of incident references from findAll().

### Verification

Main saved two incidents, retrieved INC-101, listed both incidents and caught the duplicate save of INC-101.

### Revision notes

- A final map reference still allows changes to the entries.
- putIfAbsent() returns the existing incident on a duplicate. Our repository throws the exception.
- Lookup takes O(1) on average. Insertion takes amortized O(1) on average because occasional resizing costs are spread across many inserts.
- Listing all incidents takes time proportional to map capacity plus entry count.

### Next session

Start Day 3 with IncidentService and review the rules for status transitions.

## Day 1 - 30 December 2026

### Features Implemented

- Created Priority and IncidentStatus enums.
- Created Incident model with 10 fields.
- Implemented parameterised constructor.
- Generated sequential incident IDs using a static counter.
- Assigned default status and creation timestamp.
- Created separate IncidentValidator utility class.
- Implemented input validation.
- Overrode toString().
- Created sample incidents.
- Tested invalid incident creation using try-catch.

### Java Concepts Learned

- Encapsulation and data hiding
- Private vs final
- Static vs instance variables
- Enum constants and objects
- Constructor initialisation
- Pre-increment vs post-increment
- Utility class design
- Final class and private constructor
- Static methods
- isBlank() vs isEmpty()
- Short-circuit evaluation
- IllegalArgumentException
- Exception propagation and stack trace analysis
- Try-catch execution flow

### Design Decisions

- Priority is received as input and can be reassessed.
- Error code is optional.
- Validation is separated from the Incident model.
- Validation occurs before incident ID generation.

### Next Session Starting Point

Day 2 - Incident Storage and Retrieval

- Collections Framework
- ArrayList vs HashMap
- HashMap internal working
- Generics
- Repository interface
- InMemoryIncidentRepository implementation

## Historical setup status

- Current Day: Day 0
- Current Phase: Project Setup
- Next Session: Day 1 - Incident Creation

## Day 0 - 30 December 2026

### Completed

- Created Maven project using VS Code.
- Configured Java 21.
- Understood pom.xml.
- Executed mvn clean compile successfully.
- Created six packages.

### Concepts Learned

- Maven and dependency management
- Maven project structure
- Group ID and Artifact ID
- SNAPSHOT version
- Compiler release configuration
- Maven clean and compile lifecycle

### Next Steps

- Complete Git setup.
- Create Priority.java.
- Create IncidentStatus.java.
- Create Incident.java.

---

## Daily Progress Template

### Date

### Day Number

### Features Implemented

### Java Concepts Learned

### Difficulties Faced

### Important Interview Questions

### Pending Tasks

### Next Session Starting Point
