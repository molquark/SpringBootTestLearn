# SpringBootTestLearn

写一个SpringBootDemo项目，按需添加简单功能， 然后编写单元测试和对应的集成测试。使用此项目学习SpringBoot中各种测试写法， 包含测试对应的配置以及各层各组件的Mock等。

## 技术栈

- Java 21, Spring Boot 3.5
- Maven 管理依赖
- PostgreSQL + MyBatis-Plus + Druid
- Redis (spring-data-redis)
- MongoDB (spring-data-mongodb)

## 快速开始

1. 填写 `src/main/resources/application.yml` 中留空的数据库/缓存连接信息
   （`spring.datasource`、`spring.data.redis`、`spring.data.mongodb`）。
2. 填好后删除 `application.yml` 中 `spring.autoconfigure.exclude` 配置段，以启用
   数据源 / MyBatis-Plus 自动配置。
3. 启动应用：`mvn spring-boot:run`
4. 访问 `http://localhost:8080/api/hello` 应返回 `Hello, World!`

## 运行测试

```bash
mvn test
```
