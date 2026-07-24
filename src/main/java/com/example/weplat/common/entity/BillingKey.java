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
@Table(name = "billing_keys")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BillingKey extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String billingKey;

    @Column(length = 50)
    private String cardCompany;

    @Column(length = 4)
    private String cardLastFour;

    @Column(length = 7)
    private String cardExpiry;

    @Column(nullable = false)
    private boolean defaultCard;

    @Column(nullable = false)
    private boolean active;

    public BillingKey(User user, String billingKey, String cardCompany, String cardLastFour, String cardExpiry, boolean defaultCard, boolean active) {
        this.user = user;
        this.billingKey = billingKey;
        this.cardCompany = cardCompany;
        this.cardLastFour = cardLastFour;
        this.cardExpiry = cardExpiry;
        this.defaultCard = defaultCard;
        this.active = active;
    }
}
