package org.acme.auth.domain.entity;

import lombok.Getter;
import org.acme.auth.domain.enums.UserRole;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class User {
    private final UUID id;
    private final String email;
    private final String username;
    private final String passwordHash;
    private final UserRole role;
    private final Instant createdAt;
    private final List<Session> sessions = new ArrayList<>();

    public User(String email, String username, String passwordHash, UserRole role) {
        this.id = UUID.randomUUID();
        this.email = email;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.createdAt = Instant.now();
    }

    public void addSession(Session session) {
        sessions.add(session);
    }

}
