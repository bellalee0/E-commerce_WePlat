package com.example.weplat.common.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "downloads")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Download {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_item_id")
    private OrderItem orderItem;

    @Column(nullable = false)
    private String token;

    @Column(nullable = false)
    private LocalDateTime tokenCreatedDateTime;

    @Column(nullable = false)
    private LocalDateTime tokenExpiresDateTime;

    @Column(nullable = false)
    private boolean download;

    private LocalDateTime downloadDateTime;

    public Download(User user, Product product, OrderItem orderItem, String token, LocalDateTime tokenCreatedDateTime, LocalDateTime tokenExpiresDateTime, boolean download) {
        this.user = user;
        this.product = product;
        this.orderItem = orderItem;
        this.token = token;
        this.tokenCreatedDateTime = tokenCreatedDateTime;
        this.tokenExpiresDateTime = tokenExpiresDateTime;
        this.download = download;
    }
}
