# Message Processing API

A REST API built with Java and Spring Boot for accepting, storing, retrieving, and managing messages. This project is being developed as a backend software engineering portfolio project, with an emphasis on message processing, data persistence, validation, and reliable API behavior.

## Project Overview

The Message Processing API provides endpoints for managing messages stored in a PostgreSQL database. It is designed to grow into a message-processing service that can validate, parse, transform, and track incoming messages.

The project is a work in progress. The current implementation supports message CRUD operations and request validation, with automated testing and additional processing features planned.

## Features

- Create and store messages
- Retrieve all stored messages
- Retrieve a message by its database ID
- Update a message's status
- Delete messages
- Persist message data in PostgreSQL
- Validate required message fields using Jakarta Bean Validation
- Return structured validation errors through a global exception handler
- Manually test API requests using Postman

## Tech Stack

- Java 21+
- Spring Boot
- Spring Web
- Spring Data JPA and Hibernate
- PostgreSQL
- Maven
- Jakarta Bean Validation
- Postman

## Message Structure

A message currently includes the following fields:

| Field | Description |
|-------|-------------|
| id | Database-generated identifier |
| messageId | Unique identifier for the message |
| messageType | Type of message, such as ADT |
| status | Current message status |
| payload | Message content |
| source | System or application the message came from |
| receivedAt | Time the message was received |
| processedAt | Time the message was processed, when applicable |

## API Endpoints

The API currently supports the following operations under /messages:

| Method | Endpoint | Purpose |
|--------|----------|---------|
| POST | /messages | Create a message |
| GET | /messages | Retrieve all messages |
| GET | /messages/{id} | Retrieve a message by ID |
| PATCH | /messages/{id} | Update a message's status |
| DELETE | /messages/{id} | Delete a message |

## Validation and Error Handling

Incoming message requests use Jakarta Bean Validation to reject blank values for messageId, messageType, payload, and source.

The controller uses @Valid to trigger validation. A global exception handler catches validation failures and returns a structured 400 Bad Request response with the validation messages associated with the affected fields.

## Configuration

The application requires a PostgreSQL database.

Configure the database connection in the application configuration and provide the database password through the DB_PASSWORD environment variable.

Do not commit database passwords or other secrets to source control.

## Running the Application

1. Install Java 21 or later and Maven.
2. Create a PostgreSQL database.
3. Configure the database connection in the application configuration.
4. Set the DB_PASSWORD environment variable.
5. Open a terminal in the project directory and run:

   mvn spring-boot:run

The API can then be tested using an API client such as Postman.

## Testing

The API endpoints and validation behavior have been manually tested using Postman.

Automated tests using JUnit and Mockito are planned as a future development step.

## Planned Improvements

- Add automated tests for API behavior and validation
- Implement message parsing and transformation
- Add duplicate-message detection
- Improve error handling for additional failure cases
- Add authentication and authorization
- Containerize the application with Docker and Docker Compose
- Add API documentation and project diagrams
- Expand the README with request examples and additional setup details

## Project Status

This project is under active development. Features and documentation will be updated as additional milestones are completed.

## Repository

https://github.com/Dar7hsion/message-processing-api