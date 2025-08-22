package com.example.onre.domain.lister.controller;

import com.example.onre.domain.lister.dto.req.ListerRegisterReqDto;
import com.example.onre.domain.lister.dto.res.ListerVerificationResDto;
import com.example.onre.domain.lister.service.ListerService;
import com.example.onre.domain.lister.dto.req.EmailSendReqDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/listers")
@RequiredArgsConstructor
@Tag(name = "Lister", description = "매물 등록자 인증 API")
public class ListerController {

    private final ListerService listerService;

    @PostMapping("/sms/send")
    @Operation(summary = "매물 등록자 인증 - SMS 인증번호 발송")
    public ResponseEntity<Void> sendVerificationSms(@Valid @RequestBody EmailSendReqDto req) {
        listerService.sendVerificationSms(req);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/register")
    @Operation(summary = "매물 등록자 신청 (SMS 인증 포함)")
    @SecurityRequirement(name = "JWT")
    public ResponseEntity<ListerVerificationResDto> registerAsLister(@Parameter(hidden = true) @AuthenticationPrincipal UUID userId,
                                                                    @Valid @RequestBody ListerRegisterReqDto req) {
        ListerVerificationResDto res = listerService.verifyAndRegisterLister(userId, req);
        return ResponseEntity.ok().body(res);
    }

    @GetMapping("/me")
    @Operation(summary = "나의 매물 등록자 인증 상태 조회")
    @SecurityRequirement(name = "JWT")
    public ResponseEntity<ListerVerificationResDto> getMyListerStatus(@Parameter(hidden = true) @AuthenticationPrincipal UUID userId) {
        ListerVerificationResDto res = listerService.getMyListerStatus(userId);
        return ResponseEntity.ok(res);
    }
}
