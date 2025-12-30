package org.example.todo_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.example.todo_backend.entity.Todo;

@Getter
@Builder
@AllArgsConstructor
public class TodoResponse {
  private Long id;
  private String content;
  private Integer priority;
  private Boolean done;

  // Entity를 DTO로 변환하는 정적 메서드
  public static TodoResponse from(Todo todo) {
    return TodoResponse.builder()
            .id(todo.getId())
            .content(todo.getContent())
            .priority(todo.getPriority())
            .done(todo.getDone())
            .build();
  }
}