# Big Market App V2

> 基于 DDD 分层架构实现的营销抽奖系统，覆盖活动装配、抽奖策略、奖品发放、签到返利、积分账户、库存扣减、运营查询、动态配置、分布式任务与消息补偿等营销场景。

![Java](https://img.shields.io/badge/Java-8-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.12-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Multi--Module-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![License](https://img.shields.io/badge/License-Apache%202.0-lightgrey)

## 项目简介

Big Market App V2 是一个 Java 后端营销系统示例项目，采用 Maven 多模块工程和领域驱动设计组织代码。项目围绕抽奖营销业务，提供策略装配、规则链过滤、规则树决策、活动账户、SKU 兑换、积分支付、奖品发放、行为返利、运营查询、动态配置、异步消息、任务补偿和监控接入等能力。

相比基础抽奖系统，本版本增加了 Dubbo 服务暴露、Nacos 注册中心、Zookeeper 动态配置、XXL-JOB 分布式任务、Elasticsearch 查询、Canal 数据同步、Prometheus 指标采集和 Grafana 监控展示等工程化组件。

## 核心能力

- 抽奖策略装配：将策略、奖品、权重、库存等数据预热到 Redis 缓存。
- 活动参与抽奖：创建用户参与订单，执行抽奖规则并保存中奖结果。
- 规则链与规则树：支持黑名单、权重、库存、解锁次数、兜底奖品等规则扩展。
- 活动账户额度：维护用户总额度、月额度、日额度及剩余额度。
- SKU 积分兑换：支持用户通过积分兑换活动 SKU，并发放抽奖额度。
- 签到返利：用户签到后生成返利单，通过消息流转补充活动权益。
- 积分账户：支持积分查询、积分扣减、积分订单和积分变更消息。
- 运营管理：支持上架活动查询、活动状态流转、用户抽奖订单查询。
- 动态配置：通过 Zookeeper 支持 DCC 动态配置变更。
- 异步任务：通过 RabbitMQ 和 XXL-JOB 处理奖品发放、库存清零、返利和任务补偿。
- 查询扩展：通过 Canal 同步 MySQL 数据到 Elasticsearch，并提供运营查询能力。
- 可观测性：接入 Spring Boot Actuator、Prometheus 和 Grafana。

## 技术栈

- Java 8
- Spring Boot 2.7.12
- Spring MVC / MyBatis
- MySQL 8 / HikariCP
- Redis / Redisson
- RabbitMQ
- Dubbo / Nacos
- Zookeeper
- XXL-JOB
- Elasticsearch / Canal / Kibana
- Spring Boot Actuator / Prometheus / Grafana
- Maven
- Docker / Docker Compose
- Lombok / Guava / Fastjson / Retrofit2 / JWT

## 模块结构

```text
big-market-app-v2
├── big-market-api             # 对外接口契约、请求响应 DTO、通用 RPC 响应
├── big-market-app             # Spring Boot 启动模块、配置、资源、测试、Dockerfile
├── big-market-domain          # 领域模型、领域服务、规则链、规则树、领域事件
├── big-market-infrastructure  # DAO、PO、仓储实现、Redis、MQ、ES、外部网关
├── big-market-querys          # Elasticsearch 查询模型与查询仓储
├── big-market-trigger         # HTTP 接口、Dubbo 服务、MQ 消费者、XXL-JOB 任务
├── big-market-types           # 通用枚举、异常、注解、事件、常量
├── docs/dev-ops               # Docker Compose、MySQL 初始化、Redis/RabbitMQ/Canal/监控配置
└── pom.xml                    # Maven 父工程
```

## 环境要求

- JDK 8
- Maven 3.6+
- Docker 与 Docker Compose
- MySQL 8
- Redis 6+
- RabbitMQ 3.12+
- Nacos 2.2+
- Zookeeper 3.9+
- Elasticsearch 7.17+
- XXL-JOB 2.4+

默认端口：

| 服务 | 端口 |
| --- | --- |
| 应用服务，本地 dev 配置 | `8098` |
| 应用服务，Docker Compose | `8091` |
| 前端应用，Docker Compose | `3000` |
| MySQL | `13306` |
| Redis | `16379` |
| RabbitMQ | `5672` |
| RabbitMQ Management | `15672` |
| Nacos | `8848` / `9848` |
| Zookeeper | `2181` |
| Elasticsearch | `9200` / `9300` |
| Kibana | `5601` |
| Canal Server | `11111` |
| Canal Adapter | `8082` |
| XXL-JOB Admin | `9090` |
| Prometheus | `9090` |
| Grafana | `4000` |
| phpMyAdmin | `8899` |
| Redis Admin | `8081` |

> `docs/dev-ops/docker-compose-environment.yml` 中 XXL-JOB Admin 和 Prometheus 默认都映射到宿主机 `9090`，如同时启动需要按本机情况调整其中一个端口。

## 快速开始

### 1. 启动基础环境

```bash
cd docs/dev-ops
docker compose -f docker-compose-environment.yml up -d
```

MySQL 初始化脚本位于：

```text
docs/dev-ops/mysql/sql/
├── init.sql
├── big_market.sql
├── big_market_01.sql
├── big_market_02.sql
├── nacos.sql
└── xxl_job.sql
```

### 2. 检查本地配置

应用默认 profile 为 `dev`：

```text
big-market-app/src/main/resources/application.yml
big-market-app/src/main/resources/application-dev.yml
```

本地启动前重点检查以下配置是否与 Docker 或本机环境一致：

| 配置 | 说明 |
| --- | --- |
| `server.port` | 本地应用端口，当前 dev 默认 `8098` |
| `app.config.api-version` | API 版本，默认 `v1` |
| `mini-db-router.jdbc.datasource` | 分库分表数据源，默认 `big_market`、`big_market_01`、`big_market_02` |
| `redis.sdk.config` | Redis / Redisson 连接 |
| `spring.rabbitmq` | RabbitMQ 连接与 topic |
| `dubbo.registry.address` | Dubbo 注册中心，默认 Nacos |
| `zookeeper.sdk.config` | Zookeeper 动态配置 |
| `xxl.job.admin.addresses` | XXL-JOB 调度中心地址 |
| `spring.elasticsearch.datasource.url` | Elasticsearch JDBC 查询地址 |
| `gateway.config` | 外部接口调用配置 |

### 3. 编译项目

```bash
mvn clean package
```

当前 `big-market-app` 模块的 Surefire 配置默认跳过测试。

### 4. 启动应用

```bash
java -jar big-market-app/target/big-market-app.jar
```

本地 `dev` 配置启动后默认访问：

```text
http://localhost:8098
```

## Docker 部署

构建应用镜像：

```bash
cd big-market-app
docker build -t yiersan218/big-market-app:5.1 -f ./Dockerfile .
```

或执行构建脚本：

```bash
sh build.sh
```

启动应用容器与前端容器：

```bash
cd docs/dev-ops
docker compose -f docker-compose-app.yml up -d
```

`docker-compose-app.yml` 当前使用镜像 `yiersan218/big-market-app:5.0`，如本地构建了新 tag，需要同步调整 compose 文件中的镜像版本。

## 接口说明

默认 API 版本为 `v1`。

```text
/api/v1/raffle/strategy/
/api/v1/raffle/activity/
/api/v1/raffle/erp/
/api/v1/raffle/dcc/
```

### 抽奖策略接口

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| GET | `/api/v1/raffle/strategy/strategy_armory?strategyId=100001` | 装配抽奖策略 |
| POST | `/api/v1/raffle/strategy/query_raffle_award_list` | 查询抽奖奖品列表 |
| POST | `/api/v1/raffle/strategy/query_raffle_award_list_by_token` | 根据 token 查询抽奖奖品列表 |
| POST | `/api/v1/raffle/strategy/query_raffle_strategy_rule_weight` | 查询策略权重规则 |
| POST | `/api/v1/raffle/strategy/random_raffle` | 按策略随机抽奖 |

### 抽奖活动接口

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| GET | `/api/v1/raffle/activity/query_stage_activity_id?channel=c01&source=s01` | 查询上架活动 ID |
| GET | `/api/v1/raffle/activity/armory?activityId=100301` | 装配活动与策略数据 |
| POST | `/api/v1/raffle/activity/draw` | 用户参与活动抽奖 |
| POST | `/api/v1/raffle/activity/draw_by_token` | 根据 token 参与活动抽奖 |
| POST | `/api/v1/raffle/activity/calendar_sign_rebate?userId=Yiersan218` | 用户签到返利 |
| POST | `/api/v1/raffle/activity/calendar_sign_rebate_by_token` | 根据 token 签到返利 |
| POST | `/api/v1/raffle/activity/is_calendar_sign_rebate?userId=Yiersan218` | 查询用户当日是否签到 |
| POST | `/api/v1/raffle/activity/is_calendar_sign_rebate_by_token` | 根据 token 查询当日是否签到 |
| POST | `/api/v1/raffle/activity/query_user_activity_account` | 查询用户活动账户额度 |
| POST | `/api/v1/raffle/activity/query_user_activity_account_by_token` | 根据 token 查询活动账户额度 |
| POST | `/api/v1/raffle/activity/query_sku_product_list_by_activity_id` | 查询活动 SKU 商品列表 |
| POST | `/api/v1/raffle/activity/query_user_credit_account` | 查询用户积分账户 |
| POST | `/api/v1/raffle/activity/query_user_credit_account_by_token` | 根据 token 查询积分账户 |
| POST | `/api/v1/raffle/activity/credit_pay_exchange_sku` | 积分兑换活动 SKU |
| POST | `/api/v1/raffle/activity/credit_pay_exchange_sku_by_token` | 根据 token 积分兑换活动 SKU |

### 运营接口

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| GET | `/api/v1/raffle/erp/query_user_raffle_order` | 查询用户抽奖订单运营数据 |
| GET | `/api/v1/raffle/erp/query_raffle_activity_stage_list` | 查询上架活动列表 |
| POST | `/api/v1/raffle/erp/update_stage_activity_2_active` | 将上架活动状态更新为生效 |

### 动态配置接口

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| GET | `/api/v1/raffle/dcc/update_config?key=degradeSwitch&value=open` | 更新 DCC 动态配置 |

## 请求示例

装配活动：

```bash
curl --request GET \
  --url "http://localhost:8098/api/v1/raffle/activity/armory?activityId=100301"
```

用户参与抽奖：

```bash
curl --request POST \
  --url "http://localhost:8098/api/v1/raffle/activity/draw" \
  --header "content-type: application/json" \
  --data '{
    "userId": "Yiersan218",
    "activityId": 100301
  }'
```

积分兑换 SKU：

```bash
curl --request POST \
  --url "http://localhost:8098/api/v1/raffle/activity/credit_pay_exchange_sku" \
  --header "content-type: application/json" \
  --data '{
    "userId": "Yiersan218",
    "sku": 9011
  }'
```

查询运营订单：

```bash
curl --request GET \
  --url "http://localhost:8098/api/v1/raffle/erp/query_user_raffle_order"
```

## 分布式任务

XXL-JOB 任务位于 `big-market-trigger/src/main/java/cn/bugstack/trigger/job`。

| JobHandler | 说明 |
| --- | --- |
| `SendMessageTaskJob_DB1` | 补偿发送 DB1 任务消息 |
| `SendMessageTaskJob_DB2` | 补偿发送 DB2 任务消息 |
| `UpdateActivitySkuStockJob` | 更新活动 SKU 库存 |
| `updateAwardStockJob` | 更新奖品库存 |

## 消息主题

RabbitMQ topic 配置位于 `application-dev.yml`。

| Topic | 说明 |
| --- | --- |
| `activity_sku_stock_zero` | 活动 SKU 库存清零 |
| `send_award` | 发放奖品 |
| `send_rebate` | 发放返利 |
| `credit_adjust_success` | 积分调整成功 |

## 数据与查询同步

项目通过 Canal 监听 MySQL binlog，并由 Canal Adapter 将抽奖订单等数据同步到 Elasticsearch。相关配置位于：

```text
docs/dev-ops/canal/
docs/dev-ops/canal-adapter/conf/
docs/dev-ops/canal-adapter/es7/
big-market-app/src/main/resources/mybatis/mapper/elasticsearch/
```

运营查询接口通过 `big-market-querys` 与 `big-market-infrastructure` 中的 Elasticsearch 仓储读取数据。

## 测试

测试代码位于：

```text
big-market-app/src/test/java
```

如需执行测试，先确认 MySQL、Redis、RabbitMQ、Nacos、Elasticsearch 等依赖已启动，并按本机环境调整配置：

```bash
mvn test -pl big-market-app -am -DskipTests=false
```

## 日志

日志配置位于：

```text
big-market-app/src/main/resources/logback-spring.xml
```

本地运行日志按配置输出到控制台或 `data/log`；Docker 部署时日志挂载到容器外部的 `docs/dev-ops/log`。

## 许可证

本项目使用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)。
