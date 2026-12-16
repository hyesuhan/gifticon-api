package com.gifticon.api.ocr.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ocr_jobs")
@Getter
@NoArgsConstructor
public class OcrJob {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "member_id")
  private Long memberId;

  @Column(name = "file_id")
  private Long fileId;

  @Column(length = 50)
  private String provider;

  @Enumerated(EnumType.STRING)
  @Column(length = 20)
  private OcrStatus status;

  @Column(name = "extracted_brand", length = 100)
  private String extractedBrand;

  @Column(name = "extracted_product_name", length = 200)
  private String extractedProductName;

  @Column(name = "extracted_expires_at")
  private LocalDate extractedExpiresAt;

  @Column(name = "barcode_ciphertext", length = 512)
  private byte[] barcodeCiphertext;

  @Column(name = "extracted_price")
  private Long extractedPrice;

  @Column(name = "attempt_count")
  private int attemptCount;

  @Enumerated(EnumType.STRING)
  @Column(name = "error_code", length = 30)
  private ErrorCode errorCode;

  @Column(name = "requested_at")
  private LocalDateTime requestedAt;

  @Column(name = "completed_at")
  private LocalDateTime completedAt;
}
