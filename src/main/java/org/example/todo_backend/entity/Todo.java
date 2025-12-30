package org.example.todo_backend.entity;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Todo {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String content;
  private Integer priority;
  private Boolean done;

  // 👉 DB에 INSERT 되기 직전에 실행
  @PrePersist
  public void prePersist() {
    if (priority == null) {
      priority = 3;
    }
    if (done == null) {
      done = false;
    }
  }

  public void update(String content, Integer priority, Boolean done) {
    this.content = content;
    this.priority = priority;
    this.done = done;
  }
}