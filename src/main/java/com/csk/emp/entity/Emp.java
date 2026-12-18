package com.csk.emp.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 员工实体类，对应数据库 emp 表
 * 字段：empno, ename, mgr, job, hiredate, sal, comm, deptno
 *
 * @author 陈绍坤
 */
public class Emp {

    /** 员工编号（主键） */
    private Integer empno;

    /** 员工姓名 */
    private String ename;

    /** 上级领导编号 */
    private Integer mgr;

    /** 岗位 */
    private String job;

    /** 入职日期：@DateTimeFormat 处理表单字符串绑定，@JsonFormat 处理 JSON 序列化 */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate hiredate;

    /** 月薪 */
    private BigDecimal sal;

    /** 奖金/津贴 */
    private BigDecimal comm;

    /** 部门编号 */
    private Integer deptno;

    public Emp() {
    }

    public Integer getEmpno() {
        return empno;
    }

    public void setEmpno(Integer empno) {
        this.empno = empno;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public Integer getMgr() {
        return mgr;
    }

    public void setMgr(Integer mgr) {
        this.mgr = mgr;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public LocalDate getHiredate() {
        return hiredate;
    }

    public void setHiredate(LocalDate hiredate) {
        this.hiredate = hiredate;
    }

    public BigDecimal getSal() {
        return sal;
    }

    public void setSal(BigDecimal sal) {
        this.sal = sal;
    }

    public BigDecimal getComm() {
        return comm;
    }

    public void setComm(BigDecimal comm) {
        this.comm = comm;
    }

    public Integer getDeptno() {
        return deptno;
    }

    public void setDeptno(Integer deptno) {
        this.deptno = deptno;
    }

    @Override
    public String toString() {
        return "Emp{empno=" + empno + ", ename='" + ename + "', mgr=" + mgr
                + ", job='" + job + "', hiredate=" + hiredate + ", sal=" + sal
                + ", comm=" + comm + ", deptno=" + deptno + '}';
    }
}