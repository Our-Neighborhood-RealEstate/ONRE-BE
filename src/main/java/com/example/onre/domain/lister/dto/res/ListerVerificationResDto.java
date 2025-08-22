package com.example.onre.domain.lister.dto.res;

import com.example.onre.domain.lister.entity.ListerVerification;
import com.example.onre.domain.lister.entity.VerificationStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.UUID;

@Schema(description = "매물 등록자 정보 응답 DTO")
public record ListerVerificationResDto(
        @Schema(description = "매물 등록자 인증 ID")
        UUID id,

        @Schema(description = "사용자 ID")
        UUID userId,

        @Schema(description = "실명")
        String realName,

        @Schema(description = "연락처")
        String phoneNumber,

        @Schema(description = "인증 상태 (PENDING, VERIFIED, REJECTED)")
        VerificationStatus status,

        @Schema(description = "신청일")
        LocalDateTime createdAt,

        @Schema(description = "인증 완료일")
        LocalDateTime verifiedAt
) {
    /**
     * ListerVerification 엔티티 객체를 DTO로 편리하게 변환하기 위한 정적 팩토리 메소드
     * 서비스 로직에서 이 메소드를 호출하여 응답 데이터를 구성
     */
    public static ListerVerificationResDto from(ListerVerification entity) {
        return new ListerVerificationResDto(
                entity.getId(),
                entity.getUser().getId(), // User 객체에서 ID를 가져옵니다.
                entity.getRealName(),
                entity.getPhoneNumber(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getVerifiedAt()
        );
    }
}