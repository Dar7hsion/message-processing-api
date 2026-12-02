package com.example.messageapi.service;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.messageapi.repository.MessageRepository;
import com.example.messageapi.entity.Message;

/*
 * MESSAGE SERVICE
 *
 * PURPOSE:
 * Contains the application's business logic for working with messages.
 *
 * RESPONSIBILITIES:
 * - Processes incoming Message objects.
 * - Performs application-specific operations.
 * - Calls repository methods to interact with the database.
 * - Acts as the intermediary between the controller and repository.
 *
 * INPUT:
 * - Receives Message objects and other required data from the controller
 *   or other application components.
 *
 * OUTPUT:
 * - Returns results from application operations, such as saved Message objects.
 *
 * DEPENDENCIES:
 * - Requires MessageRepository to perform database operations.
 *
 * INJECTION / CONSTRUCTION:
 * - Annotated with @Service so Spring recognizes it as a service component.
 * - Uses constructor injection to receive MessageRepository.
 * - Spring creates and manages the service object and supplies its dependency.
 * - The repository is stored in a private final field.
 *
 * IMPORTANT:
 * - Business logic belongs here rather than in the controller.
 * - Does not directly handle incoming HTTP requests.
 */

@Service
public class MessageService {

    // Stores the repository dependency
    private final MessageRepository messageRepository;

    // Constructor injection: Spring supplies the repository when creating this service
    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }
    
    // Saves a message to the database
    public Message saveMessage(Message message) {
        return messageRepository.save(message);
    }
    
    // Retrieves all messages from the database
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }
    
    // Retrieves a single message using its database ID.
    // Returns Optional<Message> because the requested message
    // might not exist in the database.
    public Optional<Message> getMessageById(Long id) {
    	return messageRepository.findById(id);
    }
    
    // Updates the status of an existing message.
    // Returns Optional<Message> because the requested record
    // might not exist in the database.
    public Optional<Message> updateMessageStatus(Long id, String status) {

    	// Look up the message using its database ID.
    	Optional<Message> message = messageRepository.findById(id);

    	// Only update the message if it exists.
    	if (message.isPresent()) {

         // Retrieve the Message object from the Optional.
         Message existingMessage = message.get();

         // Update only the status field.
         existingMessage.setStatus(status);

         // Save the updated message to the database.
         return Optional.of(messageRepository.save(existingMessage));
    	}

     // Return an empty Optional if the message wasn't found.
     return Optional.empty();
    }
    
    // Deletes a message using its database ID.
    // Returns true if the message existed and was deleted.
    // Returns false if the message could not be found.
    public boolean deleteMessage(Long id) {
    	
    	// Check whether a message with this ID exists.
    	if (messageRepository.existsById(id)) {
    		
    		// Delete the message using its database ID.
    		messageRepository.deleteById(id);
    		
    		// Confirm that the deletion was performed.
    		return true;
    		
    	}
    	
    	// Return false if no matching message exists.
    	return false;
    }  
}
