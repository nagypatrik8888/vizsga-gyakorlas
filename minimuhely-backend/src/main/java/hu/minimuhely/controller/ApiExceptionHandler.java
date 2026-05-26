package hu.minimuhely.controller;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(
            MethodArgumentNotValidException exception) {
        Map<String, String> errors = new LinkedHashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(error ->
                errors.putIfAbsent(error.getField(), error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errorResponse(errors));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidWorkshop(
            IllegalArgumentException exception) {
        Map<String, String> errors = new LinkedHashMap<>();
        errors.put("workshopId", exception.getMessage());

        return ResponseEntity.badRequest().body(errorResponse(errors));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidJson() {
        Map<String, String> errors = new LinkedHashMap<>();
        errors.put("request", "Hibás vagy hiányzó JSON törzs.");

        return ResponseEntity.badRequest().body(errorResponse(errors));
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidContentType() {
        Map<String, String> errors = new LinkedHashMap<>();
        errors.put("contentType", "A Content-Type: application/json megadása kötelező.");

        return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
                .body(errorResponse(errors));
    }

    private Map<String, Object> errorResponse(Map<String, String> errors) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", false);
        response.put("errors", errors);
        return response;
    }
}
