package com.csk.emp.mapper;

import com.csk.emp.entity.Emp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 员工表 MyBatis Mapper 接口
 * SQL 映射见 resources/mapper/EmpMapper.xml
 *
 * @author 陈绍坤
 */
public interface EmpMapper {

    /** 查询全部员工 */
    List<Emp> selectAll();

    /** 按员工编号查询 */
    Emp selectByEmpno(@Param("empno") Integer empno);

    /** 按部门编号查询 */
    List<Emp> selectByDeptno(@Param("deptno") Integer deptno);

    /** 统计员工总数 */
    int countAll();

    /** 新增员工 */
    int insert(Emp emp);

    /** 按员工编号动态更新字段（仅更新非空字段） */
    int updateByEmpno(Emp emp);
}