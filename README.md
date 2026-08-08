# SpringBootTestLearn

写一个SpringBootDemo项目，按需添加简单功能， 然后编写单元测试和对应的集成测试。使用此项目学习SpringBoot中各种测试写法， 包含测试对应的配置以及各层各组件的Mock等。

## 技术栈

- Java 21, Spring Boot 3.5
- Maven 管理依赖
- PostgreSQL + MyBatis-Plus + Druid
- Redis (spring-data-redis)
- MongoDB (spring-data-mongodb)

## 配置私有连接（重要）

仓库是公开的，真实数据库/缓存连接信息**不要提交**。使用 Spring Profile 分离：

1. 复制模板：`cp src/main/resources/application-local.yml.example src/main/resources/application-local.yml`
2. 在 `application-local.yml` 中填入 PostgreSQL / Redis / MongoDB 的真实连接信息
   （该文件已在 `.gitignore` 中，不会被提交）
3. 启动时激活 local profile：

   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=local
   ```

   IDE 中则在 Run Configuration 的 Active profiles 填 `local`。

`application-local.yml` 中的 `spring.autoconfigure.exclude: []` 会覆盖
`application.yml` 里的 exclude，自动启用数据源 / MyBatis-Plus / Redis / MongoDB。

## 运行测试

```bash
mvn test
```
