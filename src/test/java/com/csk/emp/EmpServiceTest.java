package com.csk.emp;

import com.csk.emp.entity.Emp;
import com.csk.emp.service.EmpService;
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
 * 任务1/任务2：Service 层单元测试
 * 覆盖查询业务与新增业务校验逻辑。
 *
 * @author 陈绍坤
 */
@SpringBootTest
class EmpServiceTest {

    @Autowired
    private EmpService empService;

    @Test
    @DisplayName("查询全部员工：返回14条")
    void testFindAll() {
        List<Emp> list = empService.findAll();
        assertEquals(14, list.size());
    }

    @Test
    @DisplayName("按编号查询：7369 应为 SMITH")
    void testFindByEmpno() {
        Emp emp = empService.findByEmpno(7369);
        assertNotNull(emp);
        assertEquals("SMITH", emp.getEname());
        assertEquals("CLERK", emp.getJob());
    }

    @Test
    @DisplayName("编号为空：应抛出参数异常")
    void testFindByEmpnoNull() {
        assertThrows(IllegalArgumentException.class, () -> empService.findByEmpno(null));
    }

    @Test
    @Transactional
    @DisplayName("新增员工：校验通过后成功入库并可查询")
    void testAddSuccess() {
        Emp emp = new Emp();
        emp.setEmpno(9002);
        emp.setEname("CHENSHK");
        emp.setMgr(7839);
        emp.setJob("ANALYST");
        emp.setHiredate(LocalDate.of(2026, 12, 18));
        emp.setSal(new BigDecimal("6000.00"));
        emp.setDeptno(20);

        Emp saved = empService.add(emp);
        assertNotNull(saved);
        assertEquals("CHENSHK", saved.getEname());
        assertEquals(0, new BigDecimal("6000.00").compareTo(saved.getSal()));
        assertNotNull(empService.findByEmpno(9002));
    }

    @Test
    @DisplayName("新增员工：编号重复应抛出异常")
    void testAddDuplicateEmpno() {
        Emp emp = new Emp();
        emp.setEmpno(7369); // 已存在
        emp.setEname("DUP");
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> empService.add(emp));
        assertTrue(ex.getMessage().contains("已存在"));
    }

    @Test
    @DisplayName("新增员工：缺少必填字段应抛出异常")
    void testAddMissingRequired() {
        Emp noEmpno = new Emp();
        noEmpno.setEname("NOEMPNO");
        assertThrows(IllegalArgumentException.class, () -> empService.add(noEmpno));

        Emp noEname = new Emp();
        noEname.setEmpno(9003);
        assertThrows(IllegalArgumentException.class, () -> empService.add(noEname));
    }

    @Test
    @Transactional
    @DisplayName("任务4：按empno修改字段，返回修改后最新数据，未传字段保持不变")
    void testUpdateSuccess() {
        Emp req = new Emp();
        req.setEmpno(7369);
        req.setEname("SMITH-JR");
        req.setJob("ANALYST");
        req.setSal(new BigDecimal("2000.00"));

        Emp updated = empService.update(req);
        assertNotNull(updated);
        assertEquals("SMITH-JR", updated.getEname());
        assertEquals("ANALYST", updated.getJob());
        assertEquals(0, new BigDecimal("2000.00").compareTo(updated.getSal()));
        // 未传入的字段保持原值
        assertEquals(7902, updated.getMgr());
        assertEquals(20, updated.getDeptno());
        assertEquals(LocalDate.of(1980, 12, 17), updated.getHiredate());
    }

    @Test
    @DisplayName("任务4：修改不存在的员工应抛出异常")
    void testUpdateNotFound() {
        Emp req = new Emp();
        req.setEmpno(99999);
        req.setEname("GHOST");
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> empService.update(req));
        assertTrue(ex.getMessage().contains("不存在"));
    }

    @Test
    @DisplayName("任务4：未传empno或未传任何修改字段应抛出异常")
    void testUpdateInvalidRequest() {
        assertThrows(IllegalArgumentException.class, () -> empService.update(new Emp()));

        Emp onlyEmpno = new Emp();
        onlyEmpno.setEmpno(7369);
        assertThrows(IllegalArgumentException.class, () -> empService.update(onlyEmpno));
    }
}