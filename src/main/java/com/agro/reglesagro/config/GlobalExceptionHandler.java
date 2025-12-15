package com.agro.reglesagro.config;

import com.agro.reglesagro.model.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.context.support.DefaultMessageSourceResolvable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ApiError> handleValidation(HandlerMethodValidationException ex) {

        // Collecte de toutes les erreurs
        List<ApiError.FieldErrorDetails> fieldErrors = ex.getAllErrors()
                .stream()
                .map(err -> new ApiError.FieldErrorDetails(
                        err instanceof DefaultMessageSourceResolvable ?
                                ((DefaultMessageSourceResolvable) err).getCodes()[0] :
                                "paramètre",
                        err.getDefaultMessage()
                ))
                .collect(Collectors.toList());

        // Message global dynamique
        String globalMessage = (fieldErrors.size() > 1)
                ? "Plusieurs erreurs de validation détectées."
                : "Une erreur de validation a été détectée.";

        ApiError error = new ApiError(
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                fieldErrors,
                globalMessage,
                LocalDateTime.now().toString()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
