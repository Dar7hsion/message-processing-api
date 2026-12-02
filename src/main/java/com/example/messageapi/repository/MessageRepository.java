package com.example.messageapi.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.messageapi.entity.Message;

/*
 * MESSAGE REPOSITORY
 *
 * PURPOSE:
 * Provides the application's interface for interacting with
 * the PostgreSQL database.
 *
 * RESPONSIBILITIES:
 * - Provides methods to save, retrieve, update, and delete messages.
 * - Inherits standard database operations from JpaRepository.
 * - Allows custom database query methods to be defined.
 *
 * INPUT:
 * - Receives Message objects and/or message IDs as method arguments.
 *
 * OUTPUT:
 * - Returns saved Message objects, retrieved records, lists,
 *   Optional results, counts, or other method-specific return values.
 *
 * DEPENDENCIES:
 * - Extends JpaRepository<Message, Long>.
 * - Message identifies the entity managed by this repository.
 * - Long identifies the data type of the entity's primary key.
 *
 * INJECTION / IMPLEMENTATION:
 * - Spring Data JPA automatically generates the repository implementation.
 * - Spring manages the repository object and injects it into dependent classes.
 * - We do not manually instantiate or implement the standard repository methods.
 *
 * IMPORTANT:
 * - This interface provides database access, not business logic.
 */

//public: Makes this interface accessible to other packages
//interface: Defines a contract that describes available functionality
//MessageRepository: Name of our repository interface
//
//extends: Inherits functionality from another interface
//JpaRepository: Spring Data JPA interface providing built-in database operations
//Message: The entity this repository manages
//Long: The data type of the entity's primary key
//
//Spring Data JPA automatically generates an implementation at runtime.
//We do not need to manually implement the inherited database methods.

public interface MessageRepository extends JpaRepository<Message, Long> {
	
	// JpaRepository — Available Methods
	//
	// save(entity): Saves a new entity or updates an existing entity
	// Return type: <S extends Message> S
	// Returns: The saved entity, including its generated ID.
	//
	// saveAll(entities): Saves multiple entities
	// Return type: List<S>
	// Returns: A list containing the saved entities.
	//
	// findById(id): Retrieves an entity using its primary key
	// Return type: Optional<Message>
	// Returns: An Optional containing the entity if found, otherwise an empty Optional.
	//
	// findAll(): Retrieves all entities
	// Return type: List<Message>
	// Returns: A list containing all matching entities.
	//
	// findAllById(ids): Retrieves multiple entities by their primary keys
	// Return type: List<Message>
	// Returns: A list containing the entities found for the supplied IDs.
	// Optional<Message> findById(Long id);
	// JpaRepository already provides this method.
	// Searches the database using the entity's primary key.
	// Returns Optional<Message> because the requested record
	// might not exist.
	//
	// existsById(id): Checks whether an entity exists with the specified ID
	// Return type: boolean
	// Returns: true if the entity exists; otherwise false.
	//
	// count(): Returns the total number of entities
	// Return type: long
	// Returns: The total number of records.
	//
	// deleteById(id): Deletes an entity using its primary key
	// Return type: void
	// Returns: Nothing.
	//
	// delete(entity): Deletes a specific entity
	// Return type: void
	// Returns: Nothing.
	//
	// deleteAll(): Deletes all entities
	// Return type: void
	// Returns: Nothing.
	//
	// deleteAll(entities): Deletes the specified entities
	// Return type: void
	// Returns: Nothing.
	//
	// flush(): Synchronizes pending changes with the database
	// Return type: void
	// Returns: Nothing.
	//
	// saveAndFlush(entity): Saves an entity and immediately flushes changes
	// Return type: <S extends Message> S
	// Returns: The saved entity.
	//
	// --------------------------------------------------
	// Custom Query Methods
	// These methods are declared in MessageRepository.
	// Spring Data JPA generates their implementations.
	//
	// findByStatus(String status): Retrieves all messages with the specified status
	// Return type: List<Message>
	// Returns: A list of messages matching the status.
	//
	// findBySource(String source): Retrieves all messages from a particular source
	// Return type: List<Message>
	// Returns: A list of messages matching the source.
	//
	// findBySourceAndStatus(String source, String status): Retrieves messages matching both conditions
	// Return type: List<Message>
	// Returns: A list of messages matching both the source and status.
	//
	// --------------------------------------------------
	// Imports needed for these return types:
	//
	// import java.util.List;
	// import java.util.Optional;
	//
	// Note: The generic return type <S extends Message> represents
	// Message or a subclass of Message. Our current entity uses Message.
	
}
