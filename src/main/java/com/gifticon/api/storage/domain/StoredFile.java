package com.gifticon.api.storage.domain;

import com.gifticon.api.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "stored_files")
@Getter
@NoArgsConstructor
public class StoredFile extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "uploaded_by")
  private Long uploadedBy;

  @Column(name = "bucket_name", length = 100)
  private String bucketName;

  @Column(name = "object_key", length = 500)
  private String objectKey;

  @Column(name = "original_file_name", length = 255)
  private String originalFileName;

  @Enumerated(EnumType.STRING)
  @Column(length = 50)
  private ContentType type;

  @Column(name = "file_size")
  private Long fileSize;

  @Enumerated(EnumType.STRING)
  @Column(length = 30)
  private StoredStatus status;
}
