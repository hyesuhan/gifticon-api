package com.gifticon.api.gifticon.domain;

import com.gifticon.api.common.BaseEntity;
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
@Table(name = "gifticons")
@Getter
@NoArgsConstructor
public class Gifticon extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "member_id")
  private Long memberId;

  @Column(name = "brand_id")
  private Long brandId;

  @Column(name = "image_file_id")
  private Long imageFileId;

  @Column(name = "product_name", length = 200)
  private String productName;

  @Column(name = "custom_brand_name", length = 100)
  private String customBrandName;

  @Column(name = "barcode_cipher_text", length = 512)
  private byte[] barcodeCipherText;

  @Column(name = "barcode_fingerprint", length = 64)
  private String barcodeFingerprint;

  @Column(name = "expires_at")
  private LocalDate expiresAt;

  @Enumerated(EnumType.STRING)
  @Column(length = 20)
  private GifticonStatus status;

  @Enumerated(EnumType.STRING)
  @Column(name = "registration_type", length = 20)
  private RegistrationType registrationType;

  @Column(length = 2000)
  private String text;

  @Column(name = "used_at")
  private LocalDateTime usedAt;
}
