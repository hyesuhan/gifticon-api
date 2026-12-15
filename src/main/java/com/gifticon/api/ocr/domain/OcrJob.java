package com.gifticon.api.ocr.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class OcrJob {

    @Id
    private Long id;

    private Long memberId;

    private Long fileId;

    private String provider;

    private OcrStatus status;

    private String extractedBrand;

    private String extractedProductName;

    private LocalDate extractedExpiresAt;

    private byte barcodeCiphertext;

    private Long extractedPrice;

    private int attemptCount;

    private ErrorCode errorCode;

    private LocalDateTime requestedAt;

    private LocalDateTime completedAt;
}
