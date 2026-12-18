# 员工信息管理系统（JavaEE框架技术 课程设计）

技术栈：**Maven + SpringBoot 2.7 + MyBatis + MySQL 8**

姓名：陈绍坤　学号：2024105470103

## 一、功能与任务对应

| 任务 | 内容 | 入口 |
| ---- | ---- | ---- |
| 任务1 | Maven 工程搭建、SpringBoot+MyBatis 整合、emp 查询、单元测试 | `GET /emp/list`、`GET /emp/{empno}`、`src/test/java` |
| 任务2 | update.html 新增员工页面 + 新增接口 + 功能测试 | `http://localhost:8080/update.html`、`POST /emp/add` |
| 任务3 | Git 版本管理：master 分支提交、创建 dev 分支、推送远程 | 见下文"分支说明" |
| 任务4 | PUT 修改接口（@ResponseBody 返回 JSON）、dev 分支提交、接口测试 | `PUT /emp/update`、`postman/` |

## 二、运行步骤

1. **初始化数据库**（MySQL 8，服务已启动）：

   ```bash
   mysql -uroot -p < sql/emp.sql
   ```

   创建 `javaee_emp` 库与 `emp` 表，并插入 14 条示例数据。

2. **配置数据库密码**（真实密码不写入代码库），二选一：
   - 设置环境变量 `MYSQL_PASSWORD` 为你的 MySQL root 密码；
   - 或直接修改 `src/main/resources/application.yml` 中 `password` 的默认值。

3. **运行单元测试**（任务1）：

   ```bash
   mvn test
   ```

   > 注意：单元测试基于 `sql/emp.sql` 初始化的 14 条数据编写断言。
   > 若已通过页面/接口新增过数据，请先重新执行 `sql/emp.sql` 恢复初始数据再跑测试。

4. **启动应用**：

   ```bash
   mvn spring-boot:run
   ```

   - 员工列表页：<http://localhost:8080/index.html>
   - 新增员工页（任务2）：<http://localhost:8080/update.html>

## 三、接口说明

| 方法 | 路径 | 说明 | 请求体 |
| ---- | ---- | ---- | ---- |
| GET | `/emp/list` | 查询全部员工 | 无 |
| GET | `/emp/{empno}` | 按编号查询 | 无 |
| POST | `/emp/add` | 新增员工（表单提交） | form-urlencoded |
| PUT | `/emp/update` | 按 empno 修改字段，返回修改后 JSON | JSON |

PUT 请求示例：

```http
PUT /emp/update HTTP/1.1
Content-Type: application/json

{
  "empno": 8001,
  "ename": "ZHANGSANFENG",
  "mgr": 7566,
  "job": "MANAGER",
  "hiredate": "2026-12-01",
  "sal": 8800.00
}
```

响应（`data` 为修改后的最新数据）：

```json
{
  "code": 200,
  "msg": "修改成功",
  "data": {
    "empno": 8001,
    "ename": "ZHANGSANFENG",
    "mgr": 7566,
    "job": "MANAGER",
    "hiredate": "2026-12-01",
    "sal": 8800.00,
    "comm": 500.00,
    "deptno": 20
  }
}
```

## 四、Postman 测试

导入 `postman/EmpApi.postman_collection.json`，集合内含查询、新增、PUT 修改（正常/异常）共 8 个请求用例，
`baseUrl` 变量默认 `http://localhost:8080`。

## 五、分支说明（任务3/任务4）

- `master`：任务1（项目搭建+查询+单元测试）、任务2（新增页面+接口）；
- `dev`：自 master 创建，任务4 的 PUT 修改接口在此分支开发提交；
- 远程仓库：`https://github.com/Csk6678/JavaEE-Test.git`

```bash
git push -u origin master   # 推送 master
git push -u origin dev      # 推送 dev
```

## 六、项目结构

```
employee-management
├── pom.xml                          Maven 配置（SpringBoot 父工程 + 依赖）
├── sql/emp.sql                      数据库初始化脚本
├── postman/                         Postman 接口测试集合
└── src
    ├── main
    │   ├── java/com/csk/emp
    │   │   ├── EmpApplication.java          启动类（@MapperScan）
    │   │   ├── entity/Emp.java              员工实体
    │   │   ├── mapper/EmpMapper.java        MyBatis Mapper 接口
    │   │   ├── service/                     业务接口与实现
    │   │   ├── controller/EmpController.java 控制器（GET/POST/PUT）
    │   │   └── exception/                   全局异常处理
    │   └── resources
    │       ├── application.yml              数据源 + MyBatis 配置
    │       ├── mapper/EmpMapper.xml         SQL 映射（含动态 update）
    │       └── static/                      index.html / update.html
    └── test/java/com/csk/emp                单元测试（Mapper 层 + Service 层）
```