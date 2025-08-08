package br.com.dev.todoappbackend.core.application.exceptions;

public class PasswordNotMatchException extends RuntimeException{
    public PasswordNotMatchException() {
        super("Password not match");
    }
}
