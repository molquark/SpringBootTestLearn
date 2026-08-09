package com.molquark.springboottestlearn.entity;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserTest {

    @Test
    void userExtendsBaseEntityAndCarriesRequestedFields() {
        User user = new User();

        user.setId("1001");
        user.setUsername("alice");
        user.setPassword("secret");
        user.setCreateTime(java.time.LocalDateTime.of(2026, 1, 1, 0, 0));
        user.setUpdateTime(java.time.LocalDateTime.of(2026, 1, 2, 0, 0));
        user.setCreateBy("admin");
        user.setUpdateBy("admin");

        assertThat(user).isInstanceOf(BaseEntity.class);
        assertThat(user.getId()).isEqualTo("1001");
        assertThat(user.getUsername()).isEqualTo("alice");
        assertThat(user.getPassword()).isEqualTo("secret");
        assertThat(user.getCreateTime()).isEqualTo(java.time.LocalDateTime.of(2026, 1, 1, 0, 0));
        assertThat(user.getUpdateTime()).isEqualTo(java.time.LocalDateTime.of(2026, 1, 2, 0, 0));
        assertThat(user.getCreateBy()).isEqualTo("admin");
        assertThat(user.getUpdateBy()).isEqualTo("admin");
    }

    @Test
    void userEqualityConsidersBaseEntityFields() {
        User a = new User();
        a.setId("1");
        a.setUsername("alice");
        a.setCreateBy("system");

        User b = new User();
        b.setId("1");
        b.setUsername("alice");
        b.setCreateBy("system");

        User c = new User();
        c.setId("1");
        c.setUsername("alice");
        c.setCreateBy("other");

        assertThat(a).isEqualTo(b);
        assertThat(a).isNotEqualTo(c);
    }
}
