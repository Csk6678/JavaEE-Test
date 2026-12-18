package com.csk.emp.service.impl;

import com.csk.emp.entity.Emp;
import com.csk.emp.mapper.EmpMapper;
import com.csk.emp.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 员工业务实现类
 *
 * @author 陈绍坤
 */
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Override
    public List<Emp> findAll() {
        return empMapper.selectAll();
    }

    @Override
    public Emp findByEmpno(Integer empno) {
        if (empno == null) {
            throw new IllegalArgumentException("员工编号 empno 不能为空");
        }
        return empMapper.selectByEmpno(empno);
    }

    @Override
    public List<Emp> findByDeptno(Integer deptno) {
        if (deptno == null) {
            throw new IllegalArgumentException("部门编号 deptno 不能为空");
        }
        return empMapper.selectByDeptno(deptno);
    }
}