package com.gifticon.api.member.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class EmailVerification {

  @Id private Long id;

  private String email;

  private String code;

  private int attemptCount;

  private LocalDateTime expiresAt;

  private LocalDateTime verifiedAt;
}
