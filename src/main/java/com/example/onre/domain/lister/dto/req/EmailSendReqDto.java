package com.example.onre.domain.lister.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record EmailSendReqDto(
        @NotBlank @Pattern(regexp = "^010\\d{8}$", message = "휴대폰 번호 형식이 올바르지 않습니다. ('-' 제외)")
        String email
) {
}
