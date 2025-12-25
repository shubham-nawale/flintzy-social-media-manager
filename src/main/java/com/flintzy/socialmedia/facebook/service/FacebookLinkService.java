package com.flintzy.socialmedia.facebook.service;

import com.flintzy.socialmedia.common.SocialPlatform;
import com.flintzy.socialmedia.common.exception.ResourceNotFoundException;
import com.flintzy.socialmedia.facebook.client.FacebookGraphClient;
import com.flintzy.socialmedia.facebook.dto.FacebookPageResponse;
import com.flintzy.socialmedia.facebook.entity.FacebookPage;
import com.flintzy.socialmedia.facebook.repository.FacebookPageRepository;
import com.flintzy.socialmedia.social.entity.SocialAccount;
import com.flintzy.socialmedia.social.repository.SocialAccountRepository;
import com.flintzy.socialmedia.user.entity.User;
import com.flintzy.socialmedia.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FacebookLinkService {

    private final FacebookGraphClient graphClient;
    private final UserRepository userRepository;
    private final SocialAccountRepository socialAccountRepository;
    private final FacebookPageRepository facebookPageRepository;

    public List<FacebookPageResponse> linkPages(Long userId, String userAccessToken) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        SocialAccount socialAccount =
                socialAccountRepository.findByUserAndPlatform(user, SocialPlatform.FACEBOOK)
                        .map(existing -> {
                            existing.setUserAccessToken(userAccessToken);
                            existing.setTokenExpiresAt(null); // optional
                            return socialAccountRepository.save(existing);
                        })
                        .orElseGet(() -> socialAccountRepository.save(
                                SocialAccount.builder()
                                        .user(user)
                                        .platform(SocialPlatform.FACEBOOK)
                                        .userAccessToken(userAccessToken)
                                        .createdAt(LocalDateTime.now())
                                        .build()
                        ));


        List<Map<String, Object>> pages =
                graphClient.fetchUserPages(userAccessToken);

        return pages.stream().map(page -> {

            String pageId = (String) page.get("id");
            String pageName = (String) page.get("name");
            String pageAccessToken = (String) page.get("access_token");

            facebookPageRepository.findByPageId(pageId)
                    .map(existing -> {
                        existing.setPageAccessToken(pageAccessToken);
                        existing.setPageName(pageName);
                        return facebookPageRepository.save(existing);
                    })
                    .orElseGet(() -> facebookPageRepository.save(
                            FacebookPage.builder()
                                    .socialAccount(socialAccount)
                                    .pageId(pageId)
                                    .pageName(pageName)
                                    .pageAccessToken(pageAccessToken)
                                    .build()
                    ));


            return new FacebookPageResponse(pageId, pageName);

        }).collect(Collectors.toList());
    }
}

