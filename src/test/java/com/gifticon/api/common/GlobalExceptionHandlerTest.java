package com.gifticon.api.common;

import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.gifticon.api.common.exception.BusinessException;
import com.gifticon.api.common.exception.CommonErrorCode;
import com.gifticon.api.common.exception.ErrorCode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

class GlobalExceptionHandlerTest {

  enum TestErrorCode implements ErrorCode {
    CONFLICT(HttpStatus.CONFLICT, "TEST_409_1", "이미 존재합니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;

    TestErrorCode(HttpStatus status, String code, String message) {
      this.status = status;
      this.code = code;
      this.message = message;
    }

    public HttpStatus getStatus() {
      return status;
    }

    public String getCode() {
      return code;
    }

    public String getMessage() {
      return message;
    }
  }

  record TestRequest(@NotBlank String name, @NotBlank String email) {}

  @RestController
  @Validated
  static class TestController {
    @GetMapping("/test/business-error")
    void 비즈니스에러발생() {
      throw new BusinessException(CommonErrorCode.VALIDATION_ERROR);
    }

    @GetMapping("/test/conflict")
    void 충돌에러발생() {
      throw new BusinessException(TestErrorCode.CONFLICT);
    }

    @PostMapping("/test/validate")
    String 검증(@Valid @RequestBody TestRequest request) {
      return "ok";
    }

    @GetMapping("/test/unexpected")
    void 예상치못한에러발생() {
      throw new RuntimeException("boom - should never reach client");
    }
  }

  MockMvc mockMvc;

  @BeforeEach
  void 준비() {
    mockMvc =
        MockMvcBuilders.standaloneSetup(new TestController())
            .setControllerAdvice(new GlobalExceptionHandler())
            .build();
  }

  @Test
  void 비즈니스예외는_자신의_상태와_코드를_반환한다() throws Exception {
    mockMvc
        .perform(get("/test/business-error"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("COMMON_400_1"))
        .andExpect(jsonPath("$.message").value("요청 값이 올바르지 않습니다."));
  }

  @Test
  void 비즈니스예외는_400이나500이_아닌_상태도_그대로_전달한다() throws Exception {
    mockMvc
        .perform(get("/test/conflict"))
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.code").value("TEST_409_1"));
  }

  @Test
  void 검증실패는_400과_검증오류코드를_반환한다() throws Exception {
    mockMvc
        .perform(
            post("/test/validate")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"email\":\"a@b.com\"}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("COMMON_400_1"));
  }

  @Test
  void 여러필드가_동시에_유효하지않아도_하나의_결정적인_응답을_반환한다() throws Exception {
    mockMvc
        .perform(
            post("/test/validate")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"email\":\"\"}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("COMMON_400_1"))
        .andExpect(jsonPath("$.message").value("요청 값이 올바르지 않습니다."));
  }

  @Test
  void 잘못된형식의JSON본문은_일반적인500이_아닌_400을_반환한다() throws Exception {
    mockMvc
        .perform(post("/test/validate").contentType(MediaType.APPLICATION_JSON).content("not json"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("COMMON_400_1"))
        .andExpect(
            jsonPath("$.message").value(not(org.hamcrest.Matchers.containsString("not json"))));
  }

  @Test
  void 잘못된HTTP메서드는_405와_허용되지않은메서드코드를_반환한다() throws Exception {
    mockMvc
        .perform(get("/test/validate"))
        .andExpect(status().isMethodNotAllowed())
        .andExpect(jsonPath("$.code").value("COMMON_405_1"))
        .andExpect(jsonPath("$.message").value("허용되지 않은 HTTP 메서드입니다."));
  }

  @Test
  void 지원하지않는미디어타입은_415와_해당코드를_반환한다() throws Exception {
    mockMvc
        .perform(post("/test/validate").contentType(MediaType.TEXT_PLAIN).content("name=foo"))
        .andExpect(status().isUnsupportedMediaType())
        .andExpect(jsonPath("$.code").value("COMMON_415_1"))
        .andExpect(jsonPath("$.message").value("지원하지 않는 미디어 타입입니다."));
  }

  @Test
  void 예상치못한예외는_메시지노출없이_500을_반환한다() throws Exception {
    mockMvc
        .perform(get("/test/unexpected"))
        .andExpect(status().isInternalServerError())
        .andExpect(jsonPath("$.code").value("COMMON_500_1"))
        .andExpect(jsonPath("$.message").value("서버 오류가 발생했습니다."))
        .andExpect(jsonPath("$.message").value(not(org.hamcrest.Matchers.containsString("boom"))));
  }
}
