package org.acme.auth.domain.entity;

import org.acme.auth.domain.enums.SessionStatus;

import java.math.BigInteger;
import java.time.Instant;
import java.util.UUID;

public class Session {
    private final UUID id;
    private final User user;
    private final Instant expiresAt;
    private Instant revokedAt;
    private final Instant createdAt;
    private final Instant lastActivity;
    private final String ipAddress;
    private final String userAgent;
    private final String deviceName;
    private final SessionStatus status;

    private Session(User user, SessionStatus status, Instant expiresAt, Instant revokedAt, String ipAddress, String userAgent, String deviceName) {
        this.revokedAt = revokedAt;
        this.id = UUID.randomUUID();
        this.user = user;
        this.expiresAt = expiresAt;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.deviceName = deviceName;
        this.status = status;
        this.createdAt = Instant.now();
        this.lastActivity = Instant.now();
    }

    public static Session createNew (
        User user,
        String deviceName,
        String ipAddress,
        String userAgent,
        BigInteger lifeTime
    ) {
        return new Session (
            user,
            SessionStatus.ACTIVE,
            lifeTime.longValue() > 0 ? Instant.now().plusSeconds(lifeTime.longValue()) : null,
            null,
            ipAddress,
            userAgent,
            deviceName
        );
    }

    public static Session revoke (Session session) {
        session.revokedAt = Instant.now();
        return session;
    }

    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public Instant getRevokedAt() {
        return revokedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getLastActivity() {
        return lastActivity;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public SessionStatus getStatus() {
        return status;
    }
}
