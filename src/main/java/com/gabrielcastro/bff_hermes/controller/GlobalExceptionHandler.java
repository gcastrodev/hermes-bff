package com.gabrielcastro.bff_hermes.controller;


import com.gabrielcastro.bff_hermes.infrastructure.exceptions.ConflictException;
import com.gabrielcastro.bff_hermes.infrastructure.exceptions.ForbiddenException;
import com.gabrielcastro.bff_hermes.infrastructure.exceptions.ResourceNotFoundException;
import com.gabrielcastro.bff_hermes.infrastructure.exceptions.UnauthorizedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException ex) {

    return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
  }


  @ExceptionHandler(ConflictException.class)
  public ResponseEntity<String> handleConflictException(ConflictException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
  }

  @ExceptionHandler(ForbiddenException.class)
  public ResponseEntity<String> handleForbiddenException(ForbiddenException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.FORBIDDEN);
  }

  @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<String> handleUnauthorizedException(UnauthorizedException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.UNAUTHORIZED);
  }
}
