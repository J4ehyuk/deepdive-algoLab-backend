package org.example.todo_backend;

import com.jayway.jsonpath.JsonPath;
import org.example.todo_backend.dto.TodoRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest        // 전체 컨텍스트 로드
@AutoConfigureMockMvc  // MockMvc 사용을 위한 설정
@Transactional         // 테스트 후 DB 롤백
public class TodoControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  @DisplayName("할일을 삭제하면 200 OK를 반환한다")
  void deleteTest() throws Exception {
    // 1. 삭제할 대상을 먼저 생성하고 ID를 알아냅니다
    Long id = saveDummyTodo("삭제될 데이터");

    // 2. 해당 ID로 DELETE 요청
    mockMvc.perform(delete("/api/todo/" + id))
            .andExpect(status().isOk())
            .andReturn();
  }

  @Test
  @DisplayName("특정 할일의 내용을 수정하면 변경된 데이터가 반환된다")
  void updateTest() throws Exception {
    // 1. 수정할 대상을 먼저 생성하고 ID를 알아냅니다
    Long id = saveDummyTodo("수정 전 내용");

    // 2. 새로운 내용 준비
    TodoRequest updateRequest = new TodoRequest();
    updateRequest.setContent("수정 완료!");
    updateRequest.setDone(true);

    // 3. 위에서 알아낸 ID 경로로 PATCH 요청
    mockMvc.perform(patch("/api/todo/" + id)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(updateRequest)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content").value("수정 완료!"))
            .andExpect(jsonPath("$.done").value(true));
  }



  @Test
  @DisplayName("전체 할일 목록을 조회하면 데이터가 포함되어 있어야 한다")
  void readTest() throws Exception {
    // 먼저 하나를 생성해서 데이터가 반드시 있게 만듭니다
    saveDummyTodo("조회용 데이터");

    mockMvc.perform(get("/api/todo"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(org.hamcrest.Matchers.greaterThanOrEqualTo(1)))
            .andExpect(jsonPath("$[0].content").exists());
  }


  @Test
  @DisplayName("할일을 생성하면 200 OK와 생성된 데이터를 반환한다")
  void createTest() throws Exception {

    TodoRequest request = new TodoRequest();
    request.setContent("새로운 할일");
    request.setPriority(1);
    request.setDone(false);

    mockMvc.perform(post("/api/todo")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content").value("새로운 할일"));
  }


  // ========================================================================================================
  // [공통 헬퍼 메서드] 중복되는 생성 로직
  // ========================================================================================================
  private Long saveDummyTodo(String content) throws Exception {
    TodoRequest request = new TodoRequest();
    request.setContent(content);

    MvcResult result = mockMvc.perform(post("/api/todo")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request)))
            .andReturn();

    String response = result.getResponse().getContentAsString();
    return JsonPath.parse(response).read("$.id", Long.class);
  }
}
