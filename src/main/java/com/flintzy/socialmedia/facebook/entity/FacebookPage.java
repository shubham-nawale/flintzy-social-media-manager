package com.flintzy.socialmedia.facebook.entity;

import com.flintzy.socialmedia.social.entity.SocialAccount;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "facebook_pages",
        uniqueConstraints = @UniqueConstraint(columnNames = {"pageId"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacebookPage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private SocialAccount socialAccount;

    @Column(nullable = false)
    private String pageId;

    @Column(nullable = false)
    private String pageName;

    @Column(length = 1000, nullable = false)
    private String pageAccessToken;
}
