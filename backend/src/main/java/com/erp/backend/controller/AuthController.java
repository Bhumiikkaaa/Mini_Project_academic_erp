package com.erp.backend.controller;

import com.erp.backend.dto.UserInfoDto;
import com.erp.backend.exception.NotRegisteredException;
import com.erp.backend.service.UserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRoleService userRoleService;

    // called by the frontend right after Google login to know which page to show
    @GetMapping("/me")
    public UserInfoDto me(@AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getClaimAsString("email");
        String role = userRoleService.findRole(email)
                .orElseThrow(() -> new NotRegisteredException(
                        "The account " + email + " is not registered as an Admin employee or a student"));
        return new UserInfoDto(email, jwt.getClaimAsString("name"), role);
    }
}
