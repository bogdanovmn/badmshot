package com.github.bogdanovmn.badmshot.user;

import com.github.bogdanovmn.wapp.infrastructure.security.JwtUserRegistrar;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
@RequiredArgsConstructor
@Slf4j
public class AppUserRegistrar implements JwtUserRegistrar {
    private final UserService userService;
    private final Set<UUID> registered = ConcurrentHashMap.newKeySet();

    @Override
    public boolean ensureRegistered(UUID userId, String userName) {
        if (!registered.add(userId)) {
            return true;
        }
        try {
            userService.register(userId, userName);
            return true;
        } catch (RuntimeException ex) {
            registered.remove(userId);
            log.warn("Can't register user {}: {}", userId, ex.getMessage());
            return false;
        }
    }
}
