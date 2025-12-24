package com.flintzy.social_media_manager.auth.controller;

import com.flintzy.social_media_manager.auth.dto.AuthResponse;
import com.flintzy.social_media_manager.auth.dto.GoogleLoginRequest;
import com.flintzy.social_media_manager.auth.dto.GoogleTokenInfo;
import com.flintzy.social_media_manager.auth.service.GoogleTokenVerifier;
import com.flintzy.social_media_manager.common.AuthProvider;
import com.flintzy.social_media_manager.security.JwtUtil;
import com.flintzy.social_media_manager.user.entity.User;
import com.flintzy.social_media_manager.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final GoogleTokenVerifier googleTokenVerifier;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    @PostMapping("/google")
    public AuthResponse loginWithGoogle(@RequestBody GoogleLoginRequest request) {

        GoogleTokenInfo tokenInfo =
                googleTokenVerifier.verify(request.idToken());

        User user = userRepository
                .findByEmail(tokenInfo.email())
                .orElseGet(() -> userRepository.save(
                        User.builder()
                                .email(tokenInfo.email())
                                .name(tokenInfo.name())
                                .provider(AuthProvider.GOOGLE)
                                .providerUserId(tokenInfo.sub())
                                .build()
                ));

        String jwt = jwtUtil.generateToken(user.getId(), user.getEmail());

        return new AuthResponse(jwt);
    }
}
