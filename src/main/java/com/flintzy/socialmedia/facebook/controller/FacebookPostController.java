package com.flintzy.socialmedia.facebook.controller;

import com.flintzy.socialmedia.facebook.dto.FacebookPostRequest;
import com.flintzy.socialmedia.facebook.service.FacebookPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/facebook/pages")
@RequiredArgsConstructor
public class FacebookPostController {

    private final FacebookPostService postService;

    @PostMapping("/{pageId}/posts")
    public void publishPost(
            @PathVariable String pageId,
            @RequestBody FacebookPostRequest request,
            Authentication authentication
    ) {
        System.out.println(">>> Controller hit");
        Long userId = Long.parseLong(authentication.getName());
        postService.publishPost(userId, pageId, request.message());
    }
}

