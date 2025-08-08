package br.com.dev.todoappbackend.core.application.exceptions;

public class NotFoundException extends RuntimeException{
    public  NotFoundException(){
        super("Entity not found");
    }
}
