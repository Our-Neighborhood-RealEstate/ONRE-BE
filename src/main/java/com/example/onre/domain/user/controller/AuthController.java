package com.example.onre.domain.user.controller;

import com.example.onre.domain.user.dto.req.UserSignupDto;
import com.example.onre.domain.user.dto.res.UserInfoDto;
import com.example.onre.domain.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController    // @Controller + @ResponseBody - 뷰 렌더링이 아닌 HTTP 본문(JSON/문자열 등) 을 바로 반환하는 API용 컨트롤러
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<UserInfoDto> signUp(@Valid @RequestBody UserSignupDto req) {
        UserInfoDto res = userService.originalSignUp(req);
        return ResponseEntity
                .created(URI.create("/api/users/" + res.id()))  // 자원의 위치를 알려주는 Location 헤더
                .body(res);
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> reissueToken(@CookieValue(name = "refreshToken", required = false) String refreshToken, HttpServletResponse response) {
        return userService.reissueToken(refreshToken, response);
    }

    @PostMapping("/logout")
    @Operation(summary = "로그아웃", security = @SecurityRequirement(name = "JWT"))
    public ResponseEntity<?> logout(@Parameter(hidden = true) @AuthenticationPrincipal UUID userId,
                                    HttpServletResponse response) {
        return userService.logout(userId, response);
    }

}
