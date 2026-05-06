# 线上答题系统

基于 Spring Boot 与 Vue 的在线答题系统，支持多角色用户、多种题型、在线组卷答题及成绩统计。

## 技术栈

### 后端技术
| 技术 | 版本 |
|------|------|
| Spring Boot | 2.1.2 |
| MyBatis Plus | 3.5.0 |
| MySQL | 5.7+ |
| Druid | 1.1.8 |

### 前端技术
| 技术 | 版本 |
|------|------|
| Vue | 2.5.2 |
| Element UI | 2.4.11 |
| Vue Router | 3.0.1 |
| Vuex | 3.0.1 |
| axios | 0.18.0 |
| ECharts | 4.2.0 |

## 项目结构

```
├── OnlineTestSystemApi/          # 后端 Spring Boot 项目
│   └── src/main/java/com/rabbiter/oes/
│       ├── controller/           # 控制器层（13个）
│       ├── service/              # 服务接口（13个）
│       ├── serviceimpl/          # 服务实现（13个）
│       ├── mapper/              # 数据访问层（13个）
│       ├── entity/              # 实体类（12个）
│       ├── vo/                  # 视图对象（4个）
│       ├── config/              # 配置类
│       ├── interceptor/         # 拦截器
│       └── util/                # 工具类
│
└── OnlineTestSystemVue/          # 前端 Vue 项目
    └── src/
        ├── components/          # Vue 组件
        │   ├── admin/           # 管理员模块（3个）
        │   ├── student/         # 学生模块（10个）
        │   ├── teacher/         # 教师模块（10个）
        │   ├── charts/          # 图表模块（2个）
        │   └── common/          # 公共组件（6个）
        ├── router/              # 路由配置
        ├── vuex/                # 状态管理
        └── assets/              # 静态资源
```

## 功能介绍

### 用户角色

系统支持三种用户角色：

1. **管理员**
   - 教师账号管理（添加、删除教师）
   - 系统基础运维

2. **教师**
   - 题目管理（选择题、判断题、填空题、简答题）
   - 试卷管理（创建试卷、设置题目分值）
   - 考试管理（发布考试、设置考试时间）
   - 学生管理（查看学生信息）
   - 成绩管理（查看所有学生成绩、成绩分析）

3. **学生**
   - 在线答题（选择题、判断题、填空题）
   - 成绩查询（查看历史成绩）
   - 消息中心（查看考试通知）
   - 个人中心（修改个人信息）

### 题目类型

| 题型 | 说明 |
|------|------|
| 选择题 | 单选题，支持多个选项 |
| 判断题 | 是/否 判断 |
| 填空题 | 文字填空 |
| 简答题 | 问答题（需教师批改） |

## 代码统计

| 语言/类型 | 文件数量 |
|-----------|----------|
| Java | 71 |
| Vue | 33 |
| JavaScript | 20 |
| **总计** | **124** |

## 数据库表

| 表名 | 说明 |
|------|------|
| admin | 管理员表 |
| teacher | 教师表 |
| student | 学生表 |
| multi_question | 选择题表 |
| judge_question | 判断题表 |
| fill_question | 填空题表 |
| paper_manage | 试卷表 |
| test_manage | 考试安排表 |
| score | 成绩表 |
| message | 消息表 |
| replay | 简答题回复表 |

## 环境要求

- JDK 1.8+
- Node.js 6.0+ / npm 3.0+
- MySQL 5.7+

## 快速启动

### 1. 导入数据库

创建数据库并导入 SQL 文件（需自行导出数据库结构）

### 2. 配置后端

修改 `OnlineTestSystemApi/src/main/resources/application.properties`：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. 启动后端

```bash
cd OnlineTestSystemApi
mvn spring-boot:run
```

### 4. 启动前端

```bash
cd OnlineTestSystemVue
npm install
npm run dev
```

## 项目特色

1. **前后端分离架构** - Spring Boot 提供 RESTful API，Vue 构建单页应用
2. **多种题型支持** - 覆盖主流考试题型
3. **实时成绩统计** - ECharts 可视化展示成绩分布
4. **清晰的角色权限** - 管理员、教师、学生各有独立功能模块
5. **响应式界面** - Element UI 组件库提供良好用户体验
