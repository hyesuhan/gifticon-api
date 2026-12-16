package com.gifticon.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class CommonErrorCodeTest {

  @Test
  void validationError_hasExpectedFields() {
    ErrorCode errorCode = CommonErrorCode.VALIDATION_ERROR;
    assertThat(errorCode.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(errorCode.getCode()).isEqualTo("COMMON_400_1");
    assertThat(errorCode.getMessage()).isEqualTo("요청 값이 올바르지 않습니다.");
  }

  @Test
  void internalError_hasExpectedFields() {
    ErrorCode errorCode = CommonErrorCode.INTERNAL_ERROR;
    assertThat(errorCode.getStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    assertThat(errorCode.getCode()).isEqualTo("COMMON_500_1");
    assertThat(errorCode.getMessage()).isEqualTo("서버 오류가 발생했습니다.");
  }
}
