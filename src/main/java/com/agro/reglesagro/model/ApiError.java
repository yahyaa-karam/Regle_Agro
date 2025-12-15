package com.agro.reglesagro.model;

import java.util.List;

public class ApiError {

    private int status;
    private String error;
    private List<FieldErrorDetails> errors;
    private String message;
    private String timestamp;

    public ApiError(int status, String error, List<FieldErrorDetails> errors, String message, String timestamp) {
        this.status = status;
        this.error = error;
        this.errors = errors;
        this.message = message;
        this.timestamp = timestamp;
    }

    // GETTERS & SETTERS
    public int getStatus() { return status; }
    public String getError() { return error; }
    public List<FieldErrorDetails> getErrors() { return errors; }
    public String getMessage() { return message; }
    public String getTimestamp() { return timestamp; }

    // Classe interne pour stocker les erreurs individuelles
    public static class FieldErrorDetails {
        private String field;
        private String message;

        public FieldErrorDetails(String field, String message) {
            this.field = field;
            this.message = message;
        }

        public String getField() { return field; }
        public String getMessage() { return message; }
    }
}
