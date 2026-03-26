package org.example.exception;

public class FilesNotFoundException extends RuntimeException {
    public FilesNotFoundException(String message) {
        super(message);
    }
}
