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
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "order_items")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private String productTitle;

    @Column(nullable = false)
    private Integer originalPrice;

    @Column(nullable = false)
    private Integer paidPrice;

    @Column(nullable = false)
    private boolean membershipFree;

    public OrderItem(Order order, Product product, String productTitle, Integer originalPrice, Integer paidPrice, boolean membershipFree) {
        this.order = order;
        this.product = product;
        this.productTitle = productTitle;
        this.originalPrice = originalPrice;
        this.paidPrice = paidPrice;
        this.membershipFree = membershipFree;
    }
}
