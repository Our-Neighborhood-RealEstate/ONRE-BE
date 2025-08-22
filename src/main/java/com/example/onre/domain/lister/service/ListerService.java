package com.example.onre.domain.lister.service;

import com.example.onre.domain.lister.dto.req.ListerRegisterReqDto;
import com.example.onre.domain.lister.dto.res.ListerVerificationResDto;
import com.example.onre.domain.lister.entity.ListerVerification;
import com.example.onre.domain.lister.repository.ListerVerificationRepository;
import com.example.onre.domain.user.entity.User;
import com.example.onre.domain.user.repository.UserRepository;
import com.example.onre.global.exception.CustomException;
import com.example.onre.global.exception.ErrorCode;
import com.example.onre.global.redis.VerificationCodeService;
import com.example.onre.global.email.EmailService;
import com.example.onre.domain.lister.dto.req.EmailSendReqDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ListerService {

    private final ListerVerificationRepository listerVerificationRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;
    private final VerificationCodeService verificationCodeService;
    private static final long VERIFICATION_CODE_TTL_MINUTES = 3;

    // 인증번호 발송 및 Redis 저장
    public void sendVerificationSms(EmailSendReqDto req) {
        String phoneNumber = req.phoneNumber();

        // 6자리 난수 생성
        String verificationCode = String.format("%06d", new Random().nextInt(999999));

        // SMS 발송
        String smsContent = "[ONRE] 인증번호 [" + verificationCode + "]를 입력해주세요.";
        emailService.sendEmail(phoneNumber, smsContent);

        // Redis에 인증번호 저장 (3분 유효)
        verificationCodeService.saveCode(phoneNumber, verificationCode, Duration.ofMinutes(VERIFICATION_CODE_TTL_MINUTES));
    }

    // 인증번호 검증 및 등록 신청 처리
    @Transactional
    public ListerVerificationResDto verifyAndRegisterLister(UUID userId, ListerRegisterReqDto req) {
        // 사용자 조회
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        // 이미 신청/인증된 사용자인지 확인
        if (listerVerificationRepository.existsByUserId(userId)) {
            throw new CustomException(ErrorCode.LISTER_ALREADY_EXISTS);
        }

        // Redis에서 인증번호 조회 및 검증
        String storedCode = verificationCodeService.getCode(req.phoneNumber());
        if (storedCode == null || !storedCode.equals(req.verificationCode())) {
            throw new CustomException(ErrorCode.VERIFICATION_CODE_NOT_MATCH);
        }

        // 인증 성공 시 Redis 데이터 삭제
        verificationCodeService.deleteCode(req.phoneNumber());

        // 인증 정보 생성 및 DB 저장
        ListerVerification verification = ListerVerification.create(user, req.realName(), req.phoneNumber());
        listerVerificationRepository.save(verification);

        return ListerVerificationResDto.from(verification);
    }

    // 나의 매물 등록자 인증 상태 조회
    public ListerVerificationResDto getMyListerStatus(UUID userId) {
        ListerVerification verification = listerVerificationRepository.findByUserId(userId)
                .orElseThrow(() -> new CustomException(ErrorCode.LISTER_REGISTRATION_NOT_FOUND));

        return ListerVerificationResDto.from(verification);
    }
}