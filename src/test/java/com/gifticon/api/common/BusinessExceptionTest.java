package com.gifticon.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class BusinessExceptionTest {

  @Test
  void carriesErrorCodeAndItsMessage() {
    BusinessException exception = new BusinessException(CommonErrorCode.VALIDATION_ERROR);

    assertThat(exception.getErrorCode()).isEqualTo(CommonErrorCode.VALIDATION_ERROR);
    assertThat(exception.getMessage()).isEqualTo(CommonErrorCode.VALIDATION_ERROR.getMessage());
  }
}
