package com.example.weplat.common.entity;

import com.example.weplat.common.enums.ProductFileFormat;
import com.example.weplat.common.enums.ProductStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductFileFormat fileFormat;

    @Column(nullable = false)
    private Integer price;

    @Column(nullable = false)
    private boolean membershipFree;

    private String filePath;

    @Column(nullable = false)
    private String thumbnailUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status;

    public Product(String title, String description, ProductFileFormat fileFormat, Integer price, boolean membershipFree, String filePath, String thumbnailUrl, ProductStatus status) {
        this.title = title;
        this.description = description;
        this.fileFormat = fileFormat;
        this.price = price;
        this.membershipFree = membershipFree;
        this.filePath = filePath;
        this.thumbnailUrl = thumbnailUrl;
        this.status = status;
    }
}
