package com.uniciencia.app.certify.peace.save.api.entrypoint.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import javax.servlet.http.HttpServletRequest;
import java.util.stream.Collectors;

@ControllerAdvice
public class ControllerExceptionHandler {

  private static final Logger LOGGER = LoggerFactory.getLogger(ControllerExceptionHandler.class);

  @ExceptionHandler(NoHandlerFoundException.class)
  public ResponseEntity<ApiError> noHandlerFoundException(HttpServletRequest req, NoHandlerFoundException ex) {

    var apiError = ApiError.builder()
        .error("route_not_found")
        .message("Route not found")
        .messageDetail(String.format("Route %s not found", req.getRequestURI()))
        .status(HttpStatus.NOT_FOUND.value())
        .build();
    return ResponseEntity.status(apiError.getStatus())
        .body(apiError);
  }

  @ExceptionHandler(ResourceNotFound.class)
  public ResponseEntity<ApiError> informationNotFoundException(ResourceNotFound error) {
    var apiError = ApiError.builder()
            .error("resource_not_found")
            .message("Resource not found")
            .messageDetail(String.format("There was an error:\n%s", error.getMessage()))
            .status(HttpStatus.NOT_FOUND.value())
            .build();

    LOGGER.error("Resource not found - [message:{}]", error.getMessage(), error);

    return ResponseEntity.status(apiError.getStatus())
            .body(apiError);
  }

  @ExceptionHandler(Exception.class)
  protected ResponseEntity<ApiError> handleUnknownException(Exception e) {

    var apiError = ApiError.builder()
        .error("internal_error")
        .message("Internal-Server Error")
        .messageDetail("Unexpected error, please contact IT department")
        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
        .build();

    LOGGER.error("Internal error", e);

    return ResponseEntity.status(apiError.getStatus())
        .body(apiError);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {

    var errorMessages = e.getBindingResult().getAllErrors().stream()
        .map(DefaultMessageSourceResolvable::getDefaultMessage)
        .collect(Collectors.joining(","));

    LOGGER.error("Bad Request - [message:{}]", e.getMessage(), e);

    return buildBadRequestResponseEntity(errorMessages);
  }

  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ResponseEntity<ApiError> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {

    LOGGER.error("Bad Request - [message: {}]", e.getMessage(), e);

    return buildBadRequestResponseEntity("Please provide a valid request body. Check that all values have the expected type and format.");
  }

  @ExceptionHandler(MethodArgumentTypeMismatchException.class)
  public ResponseEntity<ApiError> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {

    LOGGER.error("Bad Request - [message:{}]", e.getMessage(), e);

    return buildBadRequestResponseEntity(e.getName());
  }

  private ResponseEntity<ApiError> buildBadRequestResponseEntity(String message) {
    var apiError = ApiError.builder()
        .error("bad_request")
        .message("Request Error")
        .messageDetail(String.format("Validation error: %s", message))
        .status(HttpStatus.BAD_REQUEST.value())
        .build();

    return ResponseEntity.status(apiError.getStatus())
        .body(apiError);
  }

}
