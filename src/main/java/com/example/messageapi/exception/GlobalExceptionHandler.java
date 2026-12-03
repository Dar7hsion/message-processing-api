package com.example.messageapi.exception;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//Registers this class as a global controller exception handler.
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	// Routes validation exceptions to the method below.
	@ExceptionHandler(MethodArgumentNotValidException.class)

	// Defines a method that receives the exception and returns an HTTP response.
	public ResponseEntity<Map<String, Object>> handleValidationErrors(
			MethodArgumentNotValidException exception) {

			// Gets the result object containing details about request binding and validation.
			Map<String, String> fieldErrors = exception.getBindingResult()

            // Gets the individual errors associated with specific fields.
            .getFieldErrors()

            // Turns the collection of field errors into a stream for processing.
            .stream()

            // Collects the stream into a map, using each field name as a key.
            .collect(Collectors.toMap(

                     // Gets the name of the field that failed validation, such as "source".
                     error -> error.getField(),

                     // Gets the validation message, such as "must not be blank".
                     error -> error.getDefaultMessage(),

                     // If a field has duplicate errors, keeps the first message.
                     (first, duplicate) -> first,

                     // Creates a LinkedHashMap to hold the collected field errors.
                     LinkedHashMap::new));


			// Creates an empty map for the response JSON.
			Map<String, Object> response = new LinkedHashMap<>();

			// Adds the numeric HTTP status code, 400, to the response body.
			response.put("status", HttpStatus.BAD_REQUEST.value());

			// Adds a readable name for the HTTP error.
			response.put("error", "Bad Request");

			// Adds a general explanation of why the request was rejected.
			response.put("message", "Validation failed");

			// Adds the specific field names and their validation messages.
			response.put("fieldErrors", fieldErrors);


			// Builds a 400 Bad Request response and includes our response map as its body.
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
 		}
}

/*
 * MethodArgumentNotValidException
 *
 * Contains information about a request that failed validation.
 *
 * Exception
 * └── BindingResult
 *     ├── objectName: "message"
 *     └── fieldErrors: List<FieldError>
 *         └── FieldError
 *             ├── field: "source"
 *             ├── rejectedValue: "   "
 *             ├── code: "NotBlank"
 *             └── defaultMessage: "must not be blank"
 *
 * Data flow:
 * 1. exception.getBindingResult() gets the validation result.
 * 2. getFieldErrors() gets the list of field errors.
 * 3. stream() prepares the errors for processing.
 * 4. collect(...) processes each error and builds a map:
 *      field name -> validation message
 *      "source" -> "must not be blank"
 *
 * Note: This is a conceptual outline of the data, not the exact
 * internal implementation of Spring's exception classes.
 */
