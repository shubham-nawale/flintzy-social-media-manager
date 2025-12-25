package com.flintzy.socialmedia.social.entity;

import com.flintzy.socialmedia.common.SocialPlatform;
import com.flintzy.socialmedia.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "social_accounts",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "platform"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SocialAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SocialPlatform platform;

    @Column(length = 1000, nullable = false)
    private String userAccessToken;

    private LocalDateTime tokenExpiresAt;

    private LocalDateTime createdAt;
}
