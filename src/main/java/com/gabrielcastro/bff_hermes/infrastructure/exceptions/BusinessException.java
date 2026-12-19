package com.gabrielcastro.bff_hermes.infrastructure.exceptions;

public class BusinessException extends RuntimeException {

  public BusinessException(String message) {

    super(message);
  }

  public BusinessException(String message, Throwable cause) {

    super(message);
  }
}
