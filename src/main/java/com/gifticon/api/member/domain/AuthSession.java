package com.gifticon.api.member.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor
public class AuthSession {

    @Id
    private UUID id;

    private Member member;

    private String tokenHash;

    private LocalDateTime expiresAt;

    private LocalDateTime revokedAt;
}
