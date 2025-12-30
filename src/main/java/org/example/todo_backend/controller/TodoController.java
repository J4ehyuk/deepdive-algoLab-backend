package org.example.todo_backend.controller;


import lombok.RequiredArgsConstructor;
import org.example.todo_backend.dto.TodoRequest;
import org.example.todo_backend.dto.TodoResponse;
import org.example.todo_backend.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TodoController {

  private final TodoService todoService;

  // 할일 저장
  @PostMapping("/api/todo")
  public TodoResponse saveTodo(@RequestBody TodoRequest request) {
    return todoService.createTodo(request);
  }

  // 할일 조회
  @GetMapping("/api/todo")
  public List<TodoResponse> getTodos() {
    return todoService.findAllTodos();
  }

  // 할일 업데이트
  @PatchMapping("/api/todo/{id}")
  public TodoResponse updateTodo(@PathVariable("id") Long id, @RequestBody TodoRequest request) {
    System.out.println("수정 요청 내용: " + request.getContent());
    System.out.println("수정 요청 완료여부: " + request.getDone());

    return todoService.updateTodo(id, request);
  }

  // 할일 삭제
  @DeleteMapping("/api/todo/{id}")
  public void deleteTodo(@PathVariable Long id) {
    todoService.deleteTodo(id);
  }

}
