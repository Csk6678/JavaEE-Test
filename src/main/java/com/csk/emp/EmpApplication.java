package com.csk.emp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 员工信息管理系统启动类
 *
 * @author 陈绍坤
 */
@SpringBootApplication
@MapperScan("com.csk.emp.mapper") // 扫描 MyBatis Mapper 接口，自动生成代理实现
public class EmpApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmpApplication.class, args);
        System.out.println("====== 员工信息管理系统启动成功：http://localhost:8080 ======");
    }
}