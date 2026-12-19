package com.gabrielcastro.bff_hermes.infrastructure.exceptions;

public class ConflictException extends RuntimeException {
  public ConflictException(String message) {

    super(message);
    }

  public ConflictException(String message, Throwable cause) {

    super(message);
  }
}
