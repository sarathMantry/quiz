package com.test.quiz.security;

import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {

    public static Long getCurrentUserId() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        return (Long) auth.getDetails(); // populated in JwtFilter
    }
}
