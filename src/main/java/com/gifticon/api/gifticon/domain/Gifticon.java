package com.gifticon.api.gifticon.domain;

import com.gifticon.api.common.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
public class Gifticon extends BaseEntity {

    @Id
    private Long id;

    private Long memberId;

    private Long brandId;

    private Long imageFileId;

    private String productName;

    private String customBrandName;

    private byte barcodeCipherText;

    private String barcodeFingerprint;

    private LocalDate expiresAt;

    private GifticonStatus status;

    private RegistrationType registrationType;

    private String text;

    private LocalDateTime usedAt;



}
