package com.flintzy.social_media_manager.auth.service;

import com.flintzy.social_media_manager.auth.dto.GoogleTokenInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class GoogleTokenVerifier {

    @Value("${google.client-id}")
    private String clientId;

    private final RestTemplate restTemplate = new RestTemplate();

    public GoogleTokenInfo verify(String idToken) {
        String url = "https://oauth2.googleapis.com/tokeninfo?id_token=" + idToken;

        GoogleTokenInfo tokenInfo =
                restTemplate.getForObject(url, GoogleTokenInfo.class);

        if (tokenInfo == null) {
            throw new RuntimeException("Invalid Google token");
        }

        if (!tokenInfo.emailVerified()) {
            throw new RuntimeException("Email not verified by Google");
        }

        if (!clientId.equals(tokenInfo.aud())) {
            throw new RuntimeException("Token audience mismatch");
        }

        return tokenInfo;
    }
}
