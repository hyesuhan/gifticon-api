package com.gifticon.api.gifticon.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Brand {

    @Id
    private Long id;

    private Long categoryId;

    private String name;

    private Boolean active;
}
