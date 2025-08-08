package br.com.dev.todoappbackend.presentation.controllers;

import br.com.dev.todoappbackend.core.application.dto.TodoDto;
import br.com.dev.todoappbackend.core.application.services.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/todo")
public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public ResponseEntity<List<TodoDto>> findAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(todoService.findAll());
    }

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody TodoDto todo) {
        this.todoService.save(todo);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody TodoDto todo) {
        this.todoService.update(todo);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        this.todoService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoDto> findById(@PathVariable UUID id) {
        var todo = this.todoService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(todo);
    }
}
