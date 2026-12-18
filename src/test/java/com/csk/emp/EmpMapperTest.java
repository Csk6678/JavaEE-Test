package com.csk.emp;

import com.csk.emp.entity.Emp;
import com.csk.emp.mapper.EmpMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 任务1：Emp 员工表查询功能单元测试（Mapper 层）
 * 使用 @SpringBootTest 加载完整 Spring 容器，直连真实 MySQL 验证查询逻辑。
 * 涉及写操作的用例加 @Transactional，测试结束自动回滚，不污染数据库。
 *
 * @author 陈绍坤
 */
@SpringBootTest
class EmpMapperTest {

    @Autowired
    private EmpMapper empMapper;

    @Test
    @DisplayName("查询全部员工：应返回14条记录")
    void testSelectAll() {
        List<Emp> list = empMapper.selectAll();
        assertNotNull(list, "查询结果不应为 null");
        assertEquals(14, list.size(), "示例数据共14名员工");
        // 结果按 empno 升序排列
        assertEquals(7369, list.get(0).getEmpno());
        assertEquals(7934, list.get(list.size() - 1).getEmpno());
    }

    @Test
    @DisplayName("按编号查询：7839 应为 KING，职位 PRESIDENT，月薪 5000")
    void testSelectByEmpno() {
        Emp emp = empMapper.selectByEmpno(7839);
        assertNotNull(emp, "7839 号员工应存在");
        assertEquals("KING", emp.getEname());
        assertEquals("PRESIDENT", emp.getJob());
        assertEquals(0, new BigDecimal("5000.00").compareTo(emp.getSal()));
        assertNull(emp.getMgr(), "KING 无上级领导");
        assertEquals(10, emp.getDeptno());
    }

    @Test
    @DisplayName("按编号查询：不存在的编号应返回 null")
    void testSelectByEmpnoNotFound() {
        Emp emp = empMapper.selectByEmpno(99999);
        assertNull(emp, "不存在的员工编号应返回 null");
    }

    @Test
    @DisplayName("按部门查询：10 号部门应有3名员工")
    void testSelectByDeptno() {
        List<Emp> list = empMapper.selectByDeptno(10);
        assertEquals(3, list.size());
        assertTrue(list.stream().allMatch(e -> e.getDeptno() == 10));
    }

    @Test
    @DisplayName("统计总数：countAll 应为14")
    void testCountAll() {
        assertEquals(14, empMapper.countAll());
    }

    @Test
    @Transactional // 测试后自动回滚
    @DisplayName("新增后可按编号查到：insert + selectByEmpno 联合验证")
    void testInsertThenSelect() {
        Emp emp = new Emp();
        emp.setEmpno(9001);
        emp.setEname("TESTUSER");
        emp.setMgr(7839);
        emp.setJob("CLERK");
        emp.setHiredate(LocalDate.of(2026, 12, 18));
        emp.setSal(new BigDecimal("3500.00"));
        emp.setDeptno(10);

        assertEquals(1, empMapper.insert(emp), "应成功插入1行");

        Emp saved = empMapper.selectByEmpno(9001);
        assertNotNull(saved);
        assertEquals("TESTUSER", saved.getEname());
        assertEquals(LocalDate.of(2026, 12, 18), saved.getHiredate());
        assertEquals(0, new BigDecimal("3500.00").compareTo(saved.getSal()));
    }
}