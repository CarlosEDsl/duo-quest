package org.acme.auth.domain.entity;

import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
public class RefreshToken {
    UUID id;
    Session session;
    String tokenHash;
    UUID familyId;
    Instant createdAt;
    Instant expiresAt;
    Instant revokedAt;
    Instant revokedReason;
    RefreshToken replacedBy;

    private RefreshToken(Session session, String tokenHash, UUID familyId, Instant expiresAt) {
        this.session = session;
        this.tokenHash = tokenHash;
        this.familyId = familyId;
        this.createdAt = Instant.now();
        this.expiresAt = expiresAt;
    }

    public static RefreshToken createNew(Session session, String tokenHash, UUID familyId, Instant expiresAt) {
        return new RefreshToken(session, tokenHash, familyId, expiresAt);
    }

    public boolean isRevoked() {
        return revokedAt != null;
    }

    public boolean isExpired() {
        return expiresAt.isBefore(Instant.now());
    }

    public boolean isValid() {
        return !isRevoked() && !isExpired();
    }
}
