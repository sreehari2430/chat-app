package com.learn.chat_app.exception;

public class InvalidCredentialException extends RuntimeException {

    public InvalidCredentialException(
            String message
    ) {
        super(message);
    }
}
