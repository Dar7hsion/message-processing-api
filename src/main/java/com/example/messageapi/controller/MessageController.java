package com.example.messageapi.controller;
import org.springframework.web.bind.annotation.RestController;
import com.example.messageapi.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import com.example.messageapi.entity.Message;
/*
 * MESSAGE CONTROLLER
 *
 * PURPOSE:
 * Handles incoming HTTP requests and provides responses to external clients.
 *
 * RESPONSIBILITIES:
 * - Defines REST API endpoints.
 * - Receives incoming JSON request bodies and parameters.
 * - Passes incoming data to the service layer.
 * - Returns appropriate HTTP responses and status codes.
 *
 * INPUT:
 * - Receives HTTP requests from external clients.
 * - Accepts request bodies, path variables, and query parameters.
 *
 * OUTPUT:
 * - Returns response data, typically as JSON.
 * - Provides appropriate HTTP status codes.
 *
 * DEPENDENCIES:
 * - Requires MessageService to perform application operations.
 *
 * INJECTION / CONSTRUCTION:
 * - Annotated with @RestController so Spring recognizes it as a REST controller.
 * - Uses constructor injection to receive MessageService.
 * - Spring creates and manages the controller object and supplies its dependency.
 *
 * IMPORTANT:
 * - Handles HTTP communication, not database operations.
 * - Delegates business logic to MessageService.
 */

//Marks this class as a REST controller.
//Handles incoming HTTP requests and returns response data.
@RestController
public class MessageController {
	
	// Stores the service dependency
	private final MessageService messageService;
	
	// Constructor injection: Spring supplies MessageService
	public MessageController(MessageService messageService) {
		
		this.messageService = messageService;
	}
	
	// Handles incoming POST requests to /messages
	@PostMapping("/messages")
	public ResponseEntity<Message> createMessage(@Valid @RequestBody Message message) {

	    // Passes the incoming Message object to the service
	    Message savedMessage = messageService.saveMessage(message);

	    // Returns the saved message with HTTP 201 Created
	    return ResponseEntity.status(201).body(savedMessage);
	}
	
	@GetMapping("/messages")
	public ResponseEntity<List<Message>> getAllMesages() {
		
		// Calls the service layer to retrieve all messages.
		List<Message> messages = messageService.getAllMessages();
		
		// Returns HTTP 200 OK with the messages in the response body.
		// Same as return ResponseEntity.status(200).body(messages);
		return ResponseEntity.ok(messages);		
	}
	
	// Maps HTTP GET requests to /messages/{id}.
	// Retrieves one message using its database ID.
	@GetMapping("/messages/{id}")
	public ResponseEntity<Message> getMessageById(@PathVariable Long id) {

	    // Ask the service layer to find the requested message.
	    Optional<Message> message = messageService.getMessageById(id);

	    // If the message exists, return HTTP 200 with the message.
	    if (message.isPresent()) {
	        return ResponseEntity.ok(message.get());
	    }

	    // If the message doesn't exist, return HTTP 404 Not Found.
	    return ResponseEntity.notFound().build();
	}
	
	//@RequestBody tells Spring to read the incoming HTTP request
	//body and convert its JSON contents into a Java object. "status": "PROCESSED" -> Key: "status", Value: "PROCESSED"
	@PatchMapping("/messages/{id}")
	public ResponseEntity<Message> updateMessageStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
		
		// Extract the new status from the incoming JSON request.
		String status = request.get("status");
		
		// Ask the service layer to update the message.
		Optional<Message> updatedMessage = messageService.updateMessageStatus(id, status);
		
		// If the message exists, return HTTP 200 with the updated message.
		if (updatedMessage.isPresent()) {
			return ResponseEntity.ok(updatedMessage.get());
		}
		
		// If the message doesn't exist, return HTTP 404.
		return ResponseEntity.notFound().build();
	}
	
	// Maps HTTP DELETE requests to /messages/{id}.
	// Deletes an existing message using its database ID.
	@DeleteMapping("/messages/{id}")
	public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
		
		// Ask the service layer to delete the requested message.
		boolean deleted = messageService.deleteMessage(id);
		
		// If the message was deleted, return HTTP 204 No Content.
		if (deleted) {
			return ResponseEntity.noContent().build();
		}
		
		// If the message doesn't exist, return HTTP 404 Not Found.
		return ResponseEntity.notFound().build();
	}
}

/*
 * RESPONSE ENTITY
 *
 * ResponseEntity is a Spring class that acts as a container
 * for an HTTP response. It allows us to control:
 *
 * 1. Status Code - Indicates the result of the HTTP request.
 * 2. Headers - Provide additional information about the response.
 * 3. Body - Contains the data returned to the client.
 *
 * ResponseEntity provides static factory methods that make
 * it easier to construct HTTP responses.
 *
 * COMMON FACTORY METHODS:
 *
 * ResponseEntity.ok()
 * - Creates a 200 OK response.
 *
 * ResponseEntity.status()
 * - Creates a response with a specified HTTP status code.
 *
 * ResponseEntity.created()
 * - Creates a 201 Created response.
 *
 * ResponseEntity.accepted()
 * - Creates a 202 Accepted response.
 *
 * ResponseEntity.noContent()
 * - Creates a 204 No Content response.
 *
 * ResponseEntity.badRequest()
 * - Creates a 400 Bad Request response.
 *
 * ResponseEntity.notFound()
 * - Creates a 404 Not Found response.
 *
 * ResponseEntity.internalServerError()
 * - Creates a 500 Internal Server Error response.
 *
 * BODY AND BUILD METHODS:
 *
 * .body(object) - Adds an object to the response body.
 * .build() - Completes the response without a body.
 *
 * Example:
 * ResponseEntity.ok(messages)
 * Returns HTTP 200 with the messages in the response body.
 */

/*
 * EXAMPLE OF A COMPLETE HTTP RESPONSE
 *
 * An HTTP response consists of three main parts:
 *
 * 1. STATUS LINE
 *    HTTP/1.1 200 OK
 *    - HTTP version and status code indicating success.
 *
 * 2. RESPONSE HEADERS
 *    Content-Type: application/json
 *    - Identifies the format of the response body.
 *    Date: Tue, 01 Dec 2026 17:00:00 GMT
 *    - Indicates when the response was generated.
 *
 * 3. RESPONSE BODY
 *    {
 *      "id": 1,
 *      "messageId": "ADT-10001",
 *      "messageType": "ADT",
 *      "status": "RECEIVED",
 *      "payload": "MSH|^~\\&|HOSPITAL|FACILITY|RECEIVER|SYSTEM",
 *      "source": "HospitalA",
 *      "receivedAt": "2026-12-01T12:00:00Z",
 *      "processedAt": null
 *    }
 *    - Contains the actual message data returned to the client.
 *
 * The Controller uses ResponseEntity to control the HTTP
 * status code and response body.
 *
 * Jackson automatically converts the Java Message object
 * into JSON before it is sent to the client.
 *
 * NOTE: This is an example. Actual response headers,
 * timestamps, and message values may differ.
 */
