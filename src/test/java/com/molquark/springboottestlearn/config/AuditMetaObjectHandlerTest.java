package com.molquark.springboottestlearn.config;

import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.molquark.springboottestlearn.entity.User;
import org.apache.ibatis.builder.MapperBuilderAssistant;
import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.SystemMetaObject;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class AuditMetaObjectHandlerTest {

    private final AuditMetaObjectHandler handler = new AuditMetaObjectHandler();

    @BeforeAll
    static void registerUserTableInfo() {
        TableInfoHelper.initTableInfo(new MapperBuilderAssistant(new MybatisConfiguration(), ""), User.class);
    }

    @Test
    void insertFillSetsAllAuditFieldsWithSystemUser() {
        User user = new User();
        MetaObject metaObject = SystemMetaObject.forObject(user);

        handler.insertFill(metaObject);

        assertThat(user.getCreateTime()).isNotNull();
        assertThat(user.getUpdateTime()).isNotNull();
        assertThat(user.getCreateBy()).isEqualTo(AuditMetaObjectHandler.DEFAULT_USER);
        assertThat(user.getUpdateBy()).isEqualTo(AuditMetaObjectHandler.DEFAULT_USER);
    }

    @Test
    void insertFillDoesNotOverrideExistingCreateTime() {
        User user = new User();
        LocalDateTime existing = LocalDateTime.of(2026, 1, 1, 12, 0);
        user.setCreateTime(existing);
        MetaObject metaObject = SystemMetaObject.forObject(user);

        handler.insertFill(metaObject);

        assertThat(user.getCreateTime()).isEqualTo(existing);
        assertThat(user.getUpdateTime()).isNotNull();
    }

    @Test
    void updateFillSetsOnlyUpdateAuditFields() {
        User user = new User();
        MetaObject metaObject = SystemMetaObject.forObject(user);

        handler.updateFill(metaObject);

        assertThat(user.getCreateTime()).isNull();
        assertThat(user.getCreateBy()).isNull();
        assertThat(user.getUpdateTime()).isNotNull();
        assertThat(user.getUpdateBy()).isEqualTo(AuditMetaObjectHandler.DEFAULT_USER);
    }

    @Test
    void updateFillDoesNotOverrideExistingUpdateTime() {
        User user = new User();
        LocalDateTime existing = LocalDateTime.of(2026, 2, 2, 8, 30);
        user.setUpdateTime(existing);
        MetaObject metaObject = SystemMetaObject.forObject(user);

        handler.updateFill(metaObject);

        assertThat(user.getUpdateTime()).isEqualTo(existing);
        assertThat(user.getUpdateBy()).isEqualTo(AuditMetaObjectHandler.DEFAULT_USER);
    }
}
