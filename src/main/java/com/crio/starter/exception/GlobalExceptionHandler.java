package com.crio.starter.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MemeNotFoundException.class)
  public ResponseEntity<String> handleNotFound(MemeNotFoundException ex) {
    return new ResponseEntity<>("Meme not found", HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(DuplicateMemeException.class)
  public ResponseEntity<String> handleDuplicate(DuplicateMemeException ex) {
    return new ResponseEntity<>("Duplicate meme", HttpStatus.CONFLICT);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<String> handleValidationException(MethodArgumentNotValidException ex) {
    return new ResponseEntity<>("Bad Request - Validation Failed", HttpStatus.BAD_REQUEST);
  }
  
  @ExceptionHandler(Exception.class)
  public ResponseEntity<String> handleGeneral(Exception ex) {
    return new ResponseEntity<>("Internal Server Error",
     HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
