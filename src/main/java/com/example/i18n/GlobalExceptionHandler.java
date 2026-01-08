package com.example.i18n;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Locale;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidation(
            MethodArgumentNotValidException ex,
            Locale locale
    ) {
        String msg = messageSource.getMessage(
                "error.validation",
                null,
                locale
        );
        return ResponseEntity.badRequest().body(msg);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(Locale locale) {
        String msg = messageSource.getMessage(
                "error.notfound",
                null,
                locale
        );
        return ResponseEntity.status(404).body(msg);
    }
}

