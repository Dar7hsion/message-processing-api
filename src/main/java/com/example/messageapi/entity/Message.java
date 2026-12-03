package com.example.messageapi.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import java.time.Instant;

/*
 * MESSAGE ENTITY
 *
 * PURPOSE:
 * Defines the structure and properties of a Message object.
 * Acts as the blueprint used to create individual message objects.
 *
 * RESPONSIBILITIES:
 * - Defines the fields and data associated with a message.
 * - Maps the Java object to the PostgreSQL "messages" table.
 * - Defines database column mappings and constraints.
 * - Provides access to message data through getters and setters.
 *
 * INPUT:
 * - Receives values when a Message object is created or populated.
 *
 * OUTPUT:
 * - Provides a structured Message object containing message data.
 *
 * DATABASE INTERACTION:
 * - JPA (Jakarta Persistence API) annotations tell Hibernate how
 *   to map this Java class to a database table.
 * - Does not directly execute database operations.
 *
 * IMPORTANT:
 * - Each Message object represents an individual message.
 * - The class defines the structure, not the processing workflow.
 */

//Marks this class as a JPA entity
@Entity

//Maps this Java class to the PostgreSQL table named "messages"
@Table(name = "messages")
public class Message {
	
	// Identifies this field as the primary key
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	// Tells the database to generate this ID automatically
    // strategy: Defines how the primary key is generated
    // GenerationType.IDENTITY: Uses the database's automatic ID generation
	private Long id;
	
	// Maps this Java field to a column in the database table
	@Column(name = "message_id", nullable = false, unique = true)
	// name: The name of the database column
	// nullable: Whether the column accepts NULL values (false = not allowed)
	// unique: Whether duplicate values are allowed (true = not allowed)
	@NotBlank
	private String messageId;
	
	// Stores the healthcare message type (ADT, ORM, ORU, SIU, etc.)
	@NotBlank
	private String messageType;
	
	// Tracks the current processing state of the healthcare message
	// Examples: RECEIVED, PROCESSING, PROCESSED, REJECTED
	private String status;
	
	// Stores the actual incoming healthcare message content
	// Example: MSH|^~\&|HOSPITAL_A|...
	@Column(name = "payload", nullable = false, columnDefinition = "TEXT")
	// name: Database column name
	// nullable: Whether NULL values are allowed (false = not allowed)
	// columnDefinition: Specifies the database-specific column type
	// TEXT: PostgreSQL variable-length text type that can store large amounts of text without a declared length limit
	@NotBlank
	private String payload;
	
	// Identifies the system or facility that originated the message
	// Example: Hospital A, Laboratory System, Radiology System
	@Column(name = "source", nullable = false)
	// name: Database column name
	// nullable: Whether NULL values are allowed (false = not allowed)
	@NotBlank
	private String source;
	
	// Records when the message was received
	private Instant receivedAt;
	
	// Records when message processing was completed
	private Instant processedAt;
	
	
	public Message() {
		
	}


	public Long getId() {
		return id;
	}


	public String getMessageId() {
		return messageId;
	}


	public void setMessageId(String messageId) {
		this.messageId = messageId;
	}


	public String getMessageType() {
		return messageType;
	}


	public void setMessageType(String messageType) {
		this.messageType = messageType;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String statues) {
		this.status = statues;
	}


	public String getPayload() {
		return payload;
	}


	public void setPayload(String payload) {
		this.payload = payload;
	}


	public String getSource() {
		return source;
	}


	public void setSource(String source) {
		this.source = source;
	}


	public Instant getReceivedAt() {
		return receivedAt;
	}


	public void setReceivedAt(Instant receivedAt) {
		this.receivedAt = receivedAt;
	}


	public Instant getProcessedAt() {
		return processedAt;
	}


	public void setProcessedAt(Instant processedAt) {
		this.processedAt = processedAt;
	}
	
	
	
}
