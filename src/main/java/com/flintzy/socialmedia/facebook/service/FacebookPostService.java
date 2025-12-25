package com.flintzy.socialmedia.facebook.service;

import com.flintzy.socialmedia.facebook.client.FacebookGraphClient;
import com.flintzy.socialmedia.facebook.entity.FacebookPage;
import com.flintzy.socialmedia.facebook.repository.FacebookPageRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FacebookPostService {

    private final FacebookGraphClient graphClient;
    private final FacebookPageRepository facebookPageRepository;

    @Transactional
    public void publishPost(Long userId, String pageId, String message) {

        FacebookPage page = facebookPageRepository.findByPageId(pageId)
                .orElseThrow(() -> new RuntimeException("Page not linked"));

        if (!page.getSocialAccount().getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized page access");
        }

        graphClient.publishPost(
                page.getPageId(),
                page.getPageAccessToken(),
                message
        );
    }
}
