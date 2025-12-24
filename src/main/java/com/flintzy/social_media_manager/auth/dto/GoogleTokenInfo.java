package com.flintzy.social_media_manager.auth.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GoogleTokenInfo(
        String sub,
        String email,
        @JsonProperty("email_verified")
        boolean emailVerified,
        String name,
        String aud,
        String iss,
        Long exp
) {}
