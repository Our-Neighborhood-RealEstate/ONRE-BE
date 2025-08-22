package com.example.onre.domain.user.controller;

import com.example.onre.domain.user.dto.res.UserInfoDto;
import com.example.onre.domain.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserInfoController {
    private final UserService userService;

    @GetMapping("/me")
    @Operation(summary = "내 정보", security = @SecurityRequirement(name = "JWT"))
    public ResponseEntity<UserInfoDto> me(@Parameter(hidden = true) @AuthenticationPrincipal UUID userId) {
        UserInfoDto res = userService.me(userId);
        return ResponseEntity.ok().body(res);
    }

}
