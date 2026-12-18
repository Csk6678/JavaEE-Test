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

    @Override
    public Emp add(Emp emp) {
        // ===== 业务校验 =====
        if (emp == null || emp.getEmpno() == null) {
            throw new IllegalArgumentException("员工编号 empno 不能为空");
        }
        if (emp.getEname() == null || emp.getEname().trim().isEmpty()) {
            throw new IllegalArgumentException("员工姓名 ename 不能为空");
        }
        if (empMapper.selectByEmpno(emp.getEmpno()) != null) {
            throw new IllegalArgumentException("员工编号已存在，empno=" + emp.getEmpno());
        }
        if (emp.getSal() != null && emp.getSal().signum() < 0) {
            throw new IllegalArgumentException("月薪 sal 不能为负数");
        }
        emp.setEname(emp.getEname().trim());
        empMapper.insert(emp);
        // 返回入库后的完整数据
        return empMapper.selectByEmpno(emp.getEmpno());
    }

    @Override
    public Emp update(Emp emp) {
        // ===== 业务校验 =====
        if (emp == null || emp.getEmpno() == null) {
            throw new IllegalArgumentException("员工编号 empno 不能为空");
        }
        if (empMapper.selectByEmpno(emp.getEmpno()) == null) {
            throw new IllegalArgumentException("员工不存在，empno=" + emp.getEmpno());
        }
        boolean hasField = emp.getEname() != null || emp.getMgr() != null
                || emp.getJob() != null || emp.getHiredate() != null
                || emp.getSal() != null || emp.getComm() != null || emp.getDeptno() != null;
        if (!hasField) {
            throw new IllegalArgumentException("至少需要传入一个待修改字段（ename/mgr/job/hiredate/sal 等）");
        }
        if (emp.getSal() != null && emp.getSal().signum() < 0) {
            throw new IllegalArgumentException("月薪 sal 不能为负数");
        }
        // 动态 SQL：仅更新传入的非空字段
        empMapper.updateByEmpno(emp);
        // 重新查询，返回修改后的最新数据
        return empMapper.selectByEmpno(emp.getEmpno());
    }
}