package com.molquark.springboottestlearn.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AuditMetaObjectHandlerIntegrationTest {

    @Autowired
    private AuditMetaObjectHandler auditMetaObjectHandler;

    @Test
    void metaObjectHandlerIsRegisteredAsSpringBean() {
        assertThat(auditMetaObjectHandler).isNotNull();
    }
}
