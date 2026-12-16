package com.gifticon.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import com.gifticon.api.common.exception.CommonErrorCode;
import com.gifticon.api.common.exception.ErrorCode;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class CommonErrorCodeTest {

  @Test
  void 검증오류_코드값이_올바르다() {
    ErrorCode errorCode = CommonErrorCode.VALIDATION_ERROR;
    assertThat(errorCode.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(errorCode.getCode()).isEqualTo("COMMON_400_1");
    assertThat(errorCode.getMessage()).isEqualTo("요청 값이 올바르지 않습니다.");
  }

  @Test
  void 내부오류_코드값이_올바르다() {
    ErrorCode errorCode = CommonErrorCode.INTERNAL_ERROR;
    assertThat(errorCode.getStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
    assertThat(errorCode.getCode()).isEqualTo("COMMON_500_1");
    assertThat(errorCode.getMessage()).isEqualTo("서버 오류가 발생했습니다.");
  }

  @Test
  void 허용되지않은메서드_코드값이_올바르다() {
    ErrorCode errorCode = CommonErrorCode.METHOD_NOT_ALLOWED;
    assertThat(errorCode.getStatus()).isEqualTo(HttpStatus.METHOD_NOT_ALLOWED);
    assertThat(errorCode.getCode()).isEqualTo("COMMON_405_1");
    assertThat(errorCode.getMessage()).isEqualTo("허용되지 않은 HTTP 메서드입니다.");
  }

  @Test
  void 지원하지않는미디어타입_코드값이_올바르다() {
    ErrorCode errorCode = CommonErrorCode.UNSUPPORTED_MEDIA_TYPE;
    assertThat(errorCode.getStatus()).isEqualTo(HttpStatus.UNSUPPORTED_MEDIA_TYPE);
    assertThat(errorCode.getCode()).isEqualTo("COMMON_415_1");
    assertThat(errorCode.getMessage()).isEqualTo("지원하지 않는 미디어 타입입니다.");
  }
}
