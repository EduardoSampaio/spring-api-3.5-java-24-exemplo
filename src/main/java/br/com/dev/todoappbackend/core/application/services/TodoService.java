package br.com.dev.todoappbackend.core.application.services;

import br.com.dev.todoappbackend.core.application.dto.TodoDto;
import br.com.dev.todoappbackend.core.application.exceptions.NotFoundException;

import java.util.List;
import java.util.UUID;

public interface TodoService {
    TodoDto findById(UUID id) throws NotFoundException;
    void save(TodoDto todo);
    void deleteById(UUID id) throws NotFoundException;
    void update(TodoDto dto) throws NotFoundException;
    List<TodoDto> findAll();

}
