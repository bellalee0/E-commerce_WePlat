package com.example.weplat.common.entity;

import com.example.weplat.common.enums.SocialAccountProvider;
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
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "social_accounts")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SocialAccount extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SocialAccountProvider socialAccountProvider;

    @Column(nullable = false)
    private String providerId;

    @Column(nullable = false)
    private String providerEmail;

    public SocialAccount(User user, SocialAccountProvider socialAccountProvider, String providerId, String providerEmail) {
        this.user = user;
        this.socialAccountProvider = socialAccountProvider;
        this.providerId = providerId;
        this.providerEmail = providerEmail;
    }
}
