package br.com.dev.todoappbackend.application;

import br.com.dev.todoappbackend.core.application.dto.TodoDto;
import br.com.dev.todoappbackend.core.application.exceptions.NotFoundException;
import br.com.dev.todoappbackend.core.application.services.impl.TodoServiceImpl;
import br.com.dev.todoappbackend.core.domain.Todo;
import br.com.dev.todoappbackend.core.domain.User;
import br.com.dev.todoappbackend.infrastructure.TodoRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class TodoServiceTest {

    @InjectMocks
    private TodoServiceImpl service;

    @Mock
    private TodoRepository repository;

    @Test
    void findAll_empty() {
        when(repository.findAll()).thenReturn(Collections.emptyList());
        Assertions.assertThat(service.findAll()).isEmpty();
    }

    @Test
    void findAll_notEmpty() {
        UUID todoId = UUID.randomUUID();
        var todo1 = Todo.builder()
                .id(todoId)
                .description("Descrição")
                .title("Título")
                .isDone(false)
                .user(mock(User.class))
                .userId(UUID.randomUUID())
                .build();

        var todo = Collections.singletonList(todo1);
        when(repository.findAll()).thenReturn(todo);
        Assertions.assertThat(service.findAll()).isNotEmpty();
    }

    @Test
    void findById_notFound() {
        when(repository.findById(any(UUID.class)))
                .thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.findById(UUID.randomUUID()))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void findById_return_success() {
        UUID todoId = UUID.randomUUID();
        var todo = Todo.builder()
                .id(todoId)
                .description("Descrição")
                .title("Título")
                .isDone(false)
                .user(mock(User.class))
                .userId(UUID.randomUUID())
                .build();

        when(repository.findById(todoId))
                .thenReturn(Optional.of(todo));

        var result = service.findById(todoId);

        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result.getId()).isEqualTo(todoId);
        Assertions.assertThat(result.getTitle()).isEqualTo("Título");
    }

    @Test
    void should_save() {
        var todo = TodoDto.builder()
                .id(UUID.randomUUID())
                .description("Descrição")
                .title("Título")
                .isDone(false)
                .userId(UUID.randomUUID())
                .build();

        service.save(todo);

        verify(repository, times(1)).save(any(Todo.class));
    }

}
