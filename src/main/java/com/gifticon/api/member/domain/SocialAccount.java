package com.gifticon.api.member.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class SocialAccount {

  @Id private Long id;

  private Member member;

  private SocialProvider provider;

  private String providerId;

  private LocalDateTime createdAt;
}
