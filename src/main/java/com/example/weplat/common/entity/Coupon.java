package com.example.weplat.common.entity;

import com.example.weplat.common.enums.CouponScope;
import com.example.weplat.common.enums.DiscountType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "coupons")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Coupon extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String code;

    @Column(nullable = false)
    private String couponName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DiscountType discountType;

    @Column(nullable = false)
    private Integer discountValue;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CouponScope scope;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(nullable = false)
    private Integer totalQuantity;

    @Column(nullable = false)
    private Integer usedCount;

    @Column(nullable = false)
    private LocalDateTime startDateTime;

    @Column(nullable = false)
    private LocalDateTime endDateTime;

    @Column(nullable = false)
    private boolean active;

    public Coupon(String code, String couponName, DiscountType discountType, Integer discountValue, CouponScope scope, Product product, Integer totalQuantity, Integer usedCount, LocalDateTime startDateTime, LocalDateTime endDateTime, boolean active) {
        this.code = code;
        this.couponName = couponName;
        this.discountType = discountType;
        this.discountValue = discountValue;
        this.scope = scope;
        this.product = product;
        this.totalQuantity = totalQuantity;
        this.usedCount = usedCount;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.active = active;
    }
}
