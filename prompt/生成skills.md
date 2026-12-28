在claude中，执行以下提示词
```
帮我使用skill-creator创建一个全局skills，名字叫yszb-java-dev，这个skills主要包括的内容是：
1. 开发依据：根据API接口文档与数据表结构开发；未提供表设计时优先从@sql/yszb.sql脚本查询表结构，查询不到则询问用户是否需要新建数据表。
2. 架构要求：统一使用 Controller、Service、Mapper 三层架构，严格区分各层职责：Controller 仅接收参数与调用业务，Service 编写核心业务逻辑，Mapper负责数据库操作。
3. 实体类规则：
     - 请求入参：现有Domain无匹配实体时，在domain/DTO包下创建DTO实体，并按需添加参数校验注解；
     - 接口响应：现有实体不满足返回结构时，在domain/VO包下创建VO实体；
     - 所有实体类统一添加字段注释、标准getter/setter方法。
4. 框架注解规范：
     - Service层优先调用使用MyBatisPlus提供的方法，比较复杂的业务逻辑写上中文注释
     - 接口按需添加若依权限注解 @PreAuthorize，复杂业务方法按需添加事务注解 @Transactional。
5. 返回规范：所有接口使用项目统一响应类封装结果，分页接口使用框架标准分页对象。
6. SQL与表规范：Mapper层基于MyBatis编写SQL，表名、字段名、字段类型严格与提供的表结构或者 没有提供表的话和yszb.sql相关的字段保持一致；新建表也遵循该脚本语法规范。
7. 代码风格：统一Java驼峰命名，代码格式整洁，方法添加标准注释；优先使用项目自定义异常，不随意抛出原生异常。
```