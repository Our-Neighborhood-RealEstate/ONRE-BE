package com.example.onre.domain.lister.repository;

import com.example.onre.domain.lister.entity.ListerVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ListerVerificationRepository extends JpaRepository<ListerVerification, UUID> {
    boolean existsByUserId(UUID userId);
    Optional<ListerVerification> findByUserId(UUID uuid);
}
