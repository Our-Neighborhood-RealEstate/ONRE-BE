package com.example.onre.domain.lister.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "매물 등록자 신청 (SMS 인증 포함) 요청 DTO")
public record ListerRegisterReqDto(
        @Schema(description = "실명", example = "홍길동")
        @NotBlank(message = "실명은 필수 항목입니다.")
        @Size(min = 2, max = 20, message = "실명은 2자 이상 20자 이하로 입력해주세요.")
        String realName,

        @Schema(description = "휴대폰 번호 ('-' 제외)", example = "01012345678")
        @NotBlank(message = "휴대폰 번호는 필수 항목입니다.")
        @Pattern(regexp = "^010\\d{8}$", message = "휴대폰 번호 형식이 올바르지 않습니다.")
        String phoneNumber,

        @Schema(description = "SMS로 발송된 6자리 인증번호", example = "123456")
        @NotBlank(message = "인증번호는 필수 항목입니다.")
        @Size(min = 6, max = 6, message = "인증번호는 6자리입니다.")
        String verificationCode
) {
}
