package com.gifticon.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import com.gifticon.api.common.exception.CommonErrorCode;
import com.gifticon.api.common.exception.ErrorResponse;
import org.junit.jupiter.api.Test;

class ErrorResponseTest {

  @Test
  void 에러코드로부터_코드와_메시지를_복사한다() {
    ErrorResponse response = ErrorResponse.of(CommonErrorCode.INTERNAL_ERROR);

    assertThat(response.code()).isEqualTo("COMMON_500_1");
    assertThat(response.message()).isEqualTo("서버 오류가 발생했습니다.");
  }
}
