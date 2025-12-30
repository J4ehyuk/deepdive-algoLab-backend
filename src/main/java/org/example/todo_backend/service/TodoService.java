package org.example.todo_backend.service;


import lombok.RequiredArgsConstructor;
import org.example.todo_backend.dto.TodoRequest;
import org.example.todo_backend.dto.TodoResponse;
import org.example.todo_backend.entity.Todo;
import org.example.todo_backend.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TodoService {
  private final TodoRepository todoRepository;

  public TodoResponse createTodo(TodoRequest request) {
    Todo todo = Todo.builder()
            .content(request.getContent())
            .priority(request.getPriority())
            .done(request.getDone()) // 만약 기본값이 false라면 필터링 가능
            .build();

    Todo savedTodo = todoRepository.save(todo);
    return TodoResponse.from(savedTodo);
  }

  public List<TodoResponse> findAllTodos() {
    return todoRepository.findAll().stream()
            .map(TodoResponse::from)
            .collect(Collectors.toList());
  }

  @Transactional
  public TodoResponse updateTodo(Long id, TodoRequest request) {

    Todo todo = todoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 ID입니다."));

    // 엔티티 내부의 메서드를 호출하여 변경 (Dirty Checking)
    todo.update(request.getContent(), request.getPriority(), request.getDone());

    // 명시적으로 저장 호출 (트랜잭션이 없어도 저장되지만, 비효율적일 수 있음)
    todoRepository.save(todo);

    return TodoResponse.from(todo);
  }

  public void deleteTodo(Long id) {
    todoRepository.deleteById(id);
  }

}
