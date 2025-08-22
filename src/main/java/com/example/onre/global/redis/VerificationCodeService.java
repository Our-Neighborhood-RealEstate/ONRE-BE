package com.example.onre.global.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class VerificationCodeService {
    private final RedisTemplate<String, Object> redisTemplate;
    private static final String KEY_PREFIX = "ONRE:sms:vc:"; // SMS Verification Code

    private String keyOf(String phoneNumber) {
        return KEY_PREFIX + phoneNumber;
    }

    public void saveCode(String phoneNumber, String code, Duration ttl) {
        redisTemplate.opsForValue().set(keyOf(phoneNumber), code, ttl);  // 전화번호를 키로
    }

    public String getCode(String phoneNumber) {
        Object code = redisTemplate.opsForValue().get(keyOf(phoneNumber));
        return code != null ? code.toString() : null;
    }

    public void deleteCode(String phoneNumber) {
        redisTemplate.delete(keyOf(phoneNumber));
    }
}
