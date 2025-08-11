package com.tasklogger.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {

    private static Authentication getAuth() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    public static String getUserName() {
        Authentication auth = getAuth();
        if (auth == null || !auth.isAuthenticated() || isAnonymous(auth)) return null;

        Object principal = auth.getPrincipal();
        return (principal instanceof UserDetails)
                ? ((UserDetails) principal).getUsername()
                : principal.toString();
    }

    public static boolean isAuthenticated() {
        Authentication auth = getAuth();
        return auth != null && auth.isAuthenticated() && !isAnonymous(auth);
    }

    public static String getRole() {
        Authentication auth = getAuth();
        if (auth == null || !auth.isAuthenticated() || isAnonymous(auth)) return null;

        return auth.getAuthorities().stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .orElse(null);
    }

    private static boolean isAnonymous(Authentication auth) {
        return auth.getPrincipal() instanceof String && auth.getPrincipal().equals("anonymousUser");
    }
}
