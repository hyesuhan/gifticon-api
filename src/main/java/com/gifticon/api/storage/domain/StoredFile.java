package com.gifticon.api.storage.domain;

import com.gifticon.api.common.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class StoredFile extends BaseEntity {

    @Id
    private Long id;

    private Long uploadedBy;

    private String bucketName;

    private String objectKey;

    private String originalFileName;

    private ContentType type;

    private Long fileSize;

    private StoredStatus status;
}
