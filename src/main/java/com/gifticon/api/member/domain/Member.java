package com.gifticon.api.member.domain;

import com.gifticon.api.common.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Member extends BaseEntity {

  @Id
  private Long id;

  private String email;

  private String passwordHash;

  private String nickname;

  private AccountStatus status;

  private LocalDate verifiedAt;
}
