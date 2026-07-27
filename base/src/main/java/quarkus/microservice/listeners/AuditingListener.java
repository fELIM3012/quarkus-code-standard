package quarkus.microservice.listeners;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import org.eclipse.microprofile.jwt.Claims;
import org.eclipse.microprofile.jwt.JsonWebToken;
import quarkus.microservice.entities.BaseEditableEntity;

import java.time.Instant;

@ApplicationScoped
public class AuditingListener {

    private static final String SYSTEM_USER = "SYSTEM";

    @Inject
    JsonWebToken jwt;

    @PrePersist
    public void prePersist(Object entity) {
        if (entity instanceof BaseEditableEntity base) {
            String triggeredBy = resolveTriggeredBy();
            Instant now = Instant.now();

            base.setCreatedBy(triggeredBy);
            base.setUpdatedBy(triggeredBy);
            base.setCreatedAt(now);
            base.setUpdatedAt(now);
        }
    }

    @PreUpdate
    public void preUpdate(Object entity) {
        if (entity instanceof BaseEditableEntity base) {
            base.setUpdatedBy(resolveTriggeredBy());
            base.setUpdatedAt(Instant.now());
        }
    }

    private String resolveTriggeredBy() {
        if (jwt == null || jwt.getRawToken() == null) {
            return SYSTEM_USER;
        }

        String username = jwt.getClaim(Claims.preferred_username.name());
        return username != null ? username : SYSTEM_USER;
    }
}