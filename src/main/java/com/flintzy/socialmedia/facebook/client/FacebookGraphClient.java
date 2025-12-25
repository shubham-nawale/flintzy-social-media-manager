package com.flintzy.socialmedia.facebook.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class FacebookGraphClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> fetchUserPages(String userAccessToken) {

        String url = "https://graph.facebook.com/v24.0/me/accounts?access_token=" + userAccessToken;

        Map<String, Object> response =
                restTemplate.getForObject(url, Map.class);

        if (response == null || !response.containsKey("data")) {
            throw new RuntimeException("Invalid response from Facebook");
        }

        return (List<Map<String, Object>>) response.get("data");
    }
}
