package com.gifticon.api.member.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class PasswordResetToken {

    @Id
    private Long id;

    private Member member;

    private String tokenHash;

    private LocalDateTime expiresAt;

    private LocalDateTime consumedAt;
}
