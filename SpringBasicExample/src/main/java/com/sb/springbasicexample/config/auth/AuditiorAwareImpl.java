package com.sb.springbasicexample.config.auth;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditiorAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("Rishabh Jain");
    }
}
