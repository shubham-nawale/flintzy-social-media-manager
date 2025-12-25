package com.flintzy.socialmedia.auth.controller;

import com.flintzy.socialmedia.auth.dto.AuthResponse;
import com.flintzy.socialmedia.auth.dto.GoogleLoginRequest;
import com.flintzy.socialmedia.auth.dto.GoogleTokenInfo;
import com.flintzy.socialmedia.auth.service.GoogleTokenVerifier;
import com.flintzy.socialmedia.common.AuthProvider;
import com.flintzy.socialmedia.security.JwtUtil;
import com.flintzy.socialmedia.user.entity.User;
import com.flintzy.socialmedia.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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
