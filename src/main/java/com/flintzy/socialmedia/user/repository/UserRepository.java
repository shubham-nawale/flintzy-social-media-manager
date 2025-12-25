package com.flintzy.socialmedia.user.repository;

import com.flintzy.socialmedia.common.AuthProvider;
import com.flintzy.socialmedia.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long > {
    Optional<User> findByEmail(String email);
    Optional<User> findByProviderAndProviderUserId(AuthProvider provider, String providerUserId);
}
