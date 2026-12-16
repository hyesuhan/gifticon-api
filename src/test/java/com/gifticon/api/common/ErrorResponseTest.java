package com.gifticon.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ErrorResponseTest {

  @Test
  void of_copiesCodeAndMessageFromErrorCode() {
    ErrorResponse response = ErrorResponse.of(CommonErrorCode.INTERNAL_ERROR);

    assertThat(response.code()).isEqualTo("COMMON_500_1");
    assertThat(response.message()).isEqualTo("서버 오류가 발생했습니다.");
  }
}
