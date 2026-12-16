package com.gifticon.api.common;

import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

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
    void businessError() {
      throw new BusinessException(CommonErrorCode.VALIDATION_ERROR);
    }

    @GetMapping("/test/conflict")
    void conflict() {
      throw new BusinessException(TestErrorCode.CONFLICT);
    }

    @PostMapping("/test/validate")
    String validate(@Valid @RequestBody TestRequest request) {
      return "ok";
    }

    @GetMapping("/test/unexpected")
    void unexpected() {
      throw new RuntimeException("boom - should never reach client");
    }
  }

  MockMvc mockMvc;

  @BeforeEach
  void setUp() {
    mockMvc =
        MockMvcBuilders.standaloneSetup(new TestController())
            .setControllerAdvice(new GlobalExceptionHandler())
            .build();
  }

  @Test
  void businessException_returnsItsOwnStatusAndCode() throws Exception {
    mockMvc
        .perform(get("/test/business-error"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("COMMON_400_1"))
        .andExpect(jsonPath("$.message").value("요청 값이 올바르지 않습니다."));
  }

  @Test
  void businessException_withNon400Or500Status_passesStatusThrough() throws Exception {
    mockMvc
        .perform(get("/test/conflict"))
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.code").value("TEST_409_1"));
  }

  @Test
  void validationFailure_returns400WithValidationErrorCode() throws Exception {
    mockMvc
        .perform(
            post("/test/validate")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"email\":\"a@b.com\"}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("COMMON_400_1"));
  }

  @Test
  void validationFailure_withMultipleFieldsInvalid_stillReturnsSingleDeterministicResponse()
      throws Exception {
    // both `name` and `email` are blank: must still collapse to exactly one
    // COMMON_400_1 response, not depend on which field error Spring picks first.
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
  void malformedJsonBody_returns400NotTheGeneric500() throws Exception {
    // a client mistake (bad JSON) must surface as 400, not a 500 that implies
    // the server is broken.
    mockMvc
        .perform(post("/test/validate").contentType(MediaType.APPLICATION_JSON).content("not json"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code").value("COMMON_400_1"))
        .andExpect(
            jsonPath("$.message").value(not(org.hamcrest.Matchers.containsString("not json"))));
  }

  @Test
  void wrongHttpMethod_returns405WithMethodNotAllowedCode() throws Exception {
    mockMvc
        .perform(get("/test/validate"))
        .andExpect(status().isMethodNotAllowed())
        .andExpect(jsonPath("$.code").value("COMMON_405_1"))
        .andExpect(jsonPath("$.message").value("허용되지 않은 HTTP 메서드입니다."));
  }

  @Test
  void unsupportedMediaType_returns415WithUnsupportedMediaTypeCode() throws Exception {
    mockMvc
        .perform(post("/test/validate").contentType(MediaType.TEXT_PLAIN).content("name=foo"))
        .andExpect(status().isUnsupportedMediaType())
        .andExpect(jsonPath("$.code").value("COMMON_415_1"))
        .andExpect(jsonPath("$.message").value("지원하지 않는 미디어 타입입니다."));
  }

  @Test
  void unexpectedException_returns500WithoutLeakingExceptionMessage() throws Exception {
    mockMvc
        .perform(get("/test/unexpected"))
        .andExpect(status().isInternalServerError())
        .andExpect(jsonPath("$.code").value("COMMON_500_1"))
        .andExpect(jsonPath("$.message").value("서버 오류가 발생했습니다."))
        .andExpect(jsonPath("$.message").value(not(org.hamcrest.Matchers.containsString("boom"))));
  }
}
