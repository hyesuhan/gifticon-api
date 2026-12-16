package com.gifticon.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import com.gifticon.api.common.exception.BusinessException;
import com.gifticon.api.common.exception.CommonErrorCode;
import org.junit.jupiter.api.Test;

class BusinessExceptionTest {

  @Test
  void 에러코드와_메시지를_담는다() {
    BusinessException exception = new BusinessException(CommonErrorCode.VALIDATION_ERROR);

    assertThat(exception.getErrorCode()).isEqualTo(CommonErrorCode.VALIDATION_ERROR);
    assertThat(exception.getMessage()).isEqualTo(CommonErrorCode.VALIDATION_ERROR.getMessage());
  }
}
