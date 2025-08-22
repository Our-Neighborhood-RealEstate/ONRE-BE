package com.example.onre.domain.user.entity;

public enum UserStatus {
    UNVERIFIED, // 이메일 미인증 상태
    ACTIVE,     // 활성 상태 (정상 사용자)
    BANNED,     // 정지된 사용자
    DELETED     // 탈퇴한 사용자
}
