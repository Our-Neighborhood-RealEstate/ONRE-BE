package com.example.onre.global.auth.dto.oauth;

public interface OAuth2Response {
    String getProvider();

    String getProviderId();

    String getEmail();

    String getNickname();
}
