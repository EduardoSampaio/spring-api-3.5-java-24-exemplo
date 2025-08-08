package br.com.dev.todoappbackend.core.application.exceptions;

public class EmailAlreadyExistException  extends RuntimeException{
    public EmailAlreadyExistException() {
        super("Email already exist");
    }
}
