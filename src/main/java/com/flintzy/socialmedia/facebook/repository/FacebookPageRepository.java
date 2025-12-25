package com.flintzy.socialmedia.facebook.repository;

import com.flintzy.socialmedia.facebook.entity.FacebookPage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FacebookPageRepository extends JpaRepository<FacebookPage, Long> {
    List<FacebookPage> findBySocialAccountId(Long socialAccountId);
    Optional<FacebookPage> findByPageId(String pageId);
}
