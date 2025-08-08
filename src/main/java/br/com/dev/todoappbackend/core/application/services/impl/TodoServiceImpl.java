package br.com.dev.todoappbackend.core.application.services.impl;

import br.com.dev.todoappbackend.core.domain.Todo;
import br.com.dev.todoappbackend.core.application.dto.TodoDto;
import br.com.dev.todoappbackend.core.application.exceptions.NotFoundException;
import br.com.dev.todoappbackend.infrastructure.TodoRepository;
import br.com.dev.todoappbackend.core.application.services.TodoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TodoServiceImpl implements TodoService {
    private final TodoRepository repository;

    public TodoServiceImpl(TodoRepository repository) {
        this.repository = repository;
    }

    @Override
    public TodoDto findById(UUID id) throws  NotFoundException {
       var todo = this.repository.findById(id).orElseThrow(NotFoundException::new);

       return TodoDto.builder()
               .id(todo.getId())
               .title(todo.getTitle())
               .createdAt(todo.getCreatedAt())
               .updatedAt(todo.getUpdatedAt())
               .description(todo.getDescription())
               .isDone(todo.getIsDone())
               .userId(todo.getUserId())
               .username(todo.getUser().getUsername())
               .build();
    }

    @Override
    public void save(TodoDto todo) {
        var entity = Todo.builder()
                        .title(todo.getTitle())
                        .description(todo.getDescription())
                        .isDone(todo.getIsDone())
                        .userId(todo.getUserId())
                        .build();
        this.repository.save(entity);
    }

    @Override
    public void deleteById(UUID id) throws NotFoundException {
        if (!this.repository.existsById(id)) {
            throw new NotFoundException();
        }
        this.repository.deleteById(id);
    }

    @Override
    public void update(TodoDto dto) {
        var entity = this.repository.findById(dto.getId()).orElseThrow(NotFoundException::new);
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setIsDone(dto.getIsDone());
        this.repository.save(entity);
    }

    @Override
    public List<TodoDto> findAll() {
        return this.repository.findAll().stream()
                .map(t -> TodoDto.builder()
                        .id(t.getId())
                        .title(t.getTitle())
                        .createdAt(t.getCreatedAt())
                        .updatedAt(t.getUpdatedAt())
                        .description(t.getDescription())
                        .isDone(t.getIsDone())
                        .userId(t.getUserId())
                        .username(t.getUser().getUsername())
                        .build()).toList();
    }
}
