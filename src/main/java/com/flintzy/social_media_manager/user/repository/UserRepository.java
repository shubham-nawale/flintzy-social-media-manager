package com.flintzy.social_media_manager.user.repository;

import com.flintzy.social_media_manager.common.AuthProvider;
import com.flintzy.social_media_manager.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long > {
    Optional<User> findByEmail(String email);
    Optional<User> findByProviderAndProviderUserId(AuthProvider provider, String providerUserId);
}
