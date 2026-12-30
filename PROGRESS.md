# Smart Incident Management System - Progress Tracker

## Current Status

- Completed: Day 1
- Next Session: Day 2 - Incident Storage and Retrieval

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

## Current Status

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
