package com.example.onre.domain.lister.entity;

import com.example.onre.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;


// 매물 등록자 인증 정보를 저장하는 엔티티
@Entity
@Table(name = "lister_verification")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA는 기본 생성자를 필요로 함. PROTECTED로 안전하게 설정.
public class ListerVerification {

    @Id
    @GeneratedValue
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    // User 엔티티와 1:1 관계
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // 실명
    @Column(name = "real_name", nullable = false, length = 50)
    private String realName;

    @Column(name = "phone_number", nullable = false, length = 20)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)   // Enum 타입의 필드를 DB에 저장할 때, Enum의 이름(문자열)으로 저장하도록 설정
    @Column(nullable = false, length = 20)
    private VerificationStatus status;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // 인증이 완료된 시간을 저장하는 필드. 처음에는 null
    @Column(name = "verified_at")
    private LocalDateTime verifiedAt;

    // == 생성 로직을 위한 정적 팩토리 메서드 == //
    /**
     * ListerVerification 객체를 생성하고 초기 상태(PENDING)를 설정.
     * new 키워드 대신 이 메서드를 사용하여 객체를 생성하면, 생성 로직을 한 곳에서 관리할 수 있어 편리.
     */
    public static ListerVerification create(User user, String realName, String phoneNumber) {
        ListerVerification verification = new ListerVerification();
        verification.user = user;
        verification.realName = realName;
        verification.phoneNumber = phoneNumber;
        verification.status = VerificationStatus.PENDING; // 최초 상태는 항상 '대기'
        return verification;
    }

    // == 비즈니스 로직 == //
    /**
     * 인증 상태를 'VERIFIED'로 변경하고, 인증 완료 시간을 기록.
     * (추후 관리자 기능에서 사용)
     */
    public void approve() {
        if (this.status == VerificationStatus.PENDING) {
            this.status = VerificationStatus.VERIFIED;
            this.verifiedAt = LocalDateTime.now();
        }
    }

    /**
     * 인증 상태를 'REJECTED'로 변경.
     * (추후 관리자 기능에서 사용)
     */
    public void reject() {
        if (this.status == VerificationStatus.PENDING) {
            this.status = VerificationStatus.REJECTED;
        }
    }
}
