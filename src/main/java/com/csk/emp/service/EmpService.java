package com.csk.emp.service;

import com.csk.emp.entity.Emp;

import java.util.List;

/**
 * 员工业务接口
 *
 * @author 陈绍坤
 */
public interface EmpService {

    /** 查询全部员工 */
    List<Emp> findAll();

    /** 按员工编号查询 */
    Emp findByEmpno(Integer empno);

    /** 按部门编号查询 */
    List<Emp> findByDeptno(Integer deptno);
}