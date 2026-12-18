-- ============================================================
-- JavaEE框架技术 课程设计：员工信息管理
-- 数据库初始化脚本（MySQL 8.0）
-- 执行方式：mysql -uroot -p < sql/emp.sql
-- ============================================================

CREATE DATABASE IF NOT EXISTS javaee_emp DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE javaee_emp;

DROP TABLE IF EXISTS emp;
CREATE TABLE emp (
    empno    INT          NOT NULL COMMENT '员工编号',
    ename    VARCHAR(20)  NOT NULL COMMENT '员工姓名',
    mgr      INT          DEFAULT NULL COMMENT '上级领导编号',
    job      VARCHAR(20)  DEFAULT NULL COMMENT '岗位',
    hiredate DATE         DEFAULT NULL COMMENT '入职日期',
    sal      DECIMAL(10,2) DEFAULT NULL COMMENT '月薪',
    comm     DECIMAL(10,2) DEFAULT NULL COMMENT '奖金/津贴',
    deptno   INT          DEFAULT NULL COMMENT '部门编号',
    PRIMARY KEY (empno)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工信息表';

-- 经典示例数据
INSERT INTO emp (empno, ename, mgr, job, hiredate, sal, comm, deptno) VALUES
(7369, 'SMITH',  7902, 'CLERK',     '1980-12-17',  800.00, NULL,   20),
(7499, 'ALLEN',  7698, 'SALESMAN',  '1981-02-20', 1600.00, 300.00, 30),
(7521, 'WARD',   7698, 'SALESMAN',  '1981-02-22', 1250.00, 500.00, 30),
(7566, 'JONES',  7839, 'MANAGER',   '1981-04-02', 2975.00, NULL,   20),
(7654, 'MARTIN', 7698, 'SALESMAN',  '1981-09-28', 1250.00, 1400.00, 30),
(7698, 'BLAKE',  7839, 'MANAGER',   '1981-05-01', 2850.00, NULL,   30),
(7782, 'CLARK',  7839, 'MANAGER',   '1981-06-09', 2450.00, NULL,   10),
(7788, 'SCOTT',  7566, 'ANALYST',   '1987-04-19', 3000.00, NULL,   20),
(7839, 'KING',   NULL, 'PRESIDENT', '1981-11-17', 5000.00, NULL,   10),
(7844, 'TURNER', 7698, 'SALESMAN',  '1981-09-08', 1500.00, 0.00,   30),
(7876, 'ADAMS',  7788, 'CLERK',     '1987-05-23', 1100.00, NULL,   20),
(7900, 'JAMES',  7698, 'CLERK',     '1981-12-03',  950.00, NULL,   30),
(7902, 'FORD',   7566, 'ANALYST',   '1981-12-03', 3000.00, NULL,   20),
(7934, 'MILLER', 7782, 'CLERK',     '1982-01-23', 1300.00, NULL,   10);