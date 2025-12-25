package com.flintzy.socialmedia.facebook.controller;

import com.flintzy.socialmedia.facebook.dto.FacebookLinkRequest;
import com.flintzy.socialmedia.facebook.dto.FacebookPageResponse;
import com.flintzy.socialmedia.facebook.service.FacebookLinkService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/facebook/pages")
@RequiredArgsConstructor
public class FacebookLinkController {

    private final FacebookLinkService linkService;

    @PostMapping("/link")
    public List<FacebookPageResponse> linkPages(
            @RequestBody FacebookLinkRequest request,
            Authentication authentication
    ) {

        Long userId = Long.parseLong(authentication.getName());

        return linkService.linkPages(userId, request.userAccessToken());
    }
}
