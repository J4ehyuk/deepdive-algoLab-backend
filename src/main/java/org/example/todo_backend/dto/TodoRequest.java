package org.example.todo_backend.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TodoRequest { // 등록 및 수정용
  private String content;
  private Integer priority;
  private Boolean done;
}