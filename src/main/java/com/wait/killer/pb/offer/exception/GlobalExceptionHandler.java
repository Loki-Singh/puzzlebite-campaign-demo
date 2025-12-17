package com.wait.killer.pb.offer.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class.getName());

    // Below implementation is for the reference purpose . Actual should be written carefully and by following the best practices.
    @ExceptionHandler(PBResourceNotFoundCustomException.class)
    public ProblemDetail handleResourceNotFoundException(PBResourceNotFoundCustomException ex) {
        LOGGER.error(ex.getMessage());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problemDetail.setTitle("Requested Resource Not Found");
        // Optional: add a custom type URI
        problemDetail.setType(URI.create("https://example.com/errors/not-found"));
        return problemDetail;
    }

    // Or You can add more exception handlers for other types of exceptions
    @ExceptionHandler(value = {Exception.class})
    public ResponseEntity<PBCustomErrorResponse> handleGenericException(Exception ex) {
        LOGGER.error(ex.getMessage());
        PBCustomErrorResponse error = new PBCustomErrorResponse();
        error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.setMessage("An unexpected error occurred: " + ex.getMessage());
        error.setTimestamp(System.currentTimeMillis());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

