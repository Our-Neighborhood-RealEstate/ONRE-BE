package com.example.onre.domain.user.dto.res;

import java.util.UUID;

public record UserInfoDto(UUID id, String email, String nickname) {
}
