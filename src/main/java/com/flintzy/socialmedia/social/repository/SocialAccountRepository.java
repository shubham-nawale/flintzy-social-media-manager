package com.flintzy.socialmedia.social.repository;


import com.flintzy.socialmedia.common.SocialPlatform;
import com.flintzy.socialmedia.social.entity.SocialAccount;
import com.flintzy.socialmedia.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SocialAccountRepository extends JpaRepository<SocialAccount, Long> {
    Optional<SocialAccount> findByUserAndPlatform(User user, SocialPlatform platform);
}
