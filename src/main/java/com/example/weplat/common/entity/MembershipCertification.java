package com.example.weplat.common.entity;

import com.example.weplat.common.enums.MembershipStatus;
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
@Table(name = "membership_certifications")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MembershipCertification extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String youtubeChannelId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MembershipStatus membershipStatus;

    private LocalDateTime certifiedDateTime;

    private LocalDateTime revokedDateTime;

    public MembershipCertification(User user, String youtubeChannelId) {
        this.user = user;
        this.youtubeChannelId = youtubeChannelId;
        this.membershipStatus = MembershipStatus.PENDING;
        this.certifiedDateTime = null;
        this.revokedDateTime = null;
    }
}
