package com.csk.emp.controller;

import com.csk.emp.entity.Emp;
import com.csk.emp.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 员工信息控制器
 *
 * @author 陈绍坤
 */
@Controller
@RequestMapping("/emp")
public class EmpController {

    @Autowired
    private EmpService empService;

    /**
     * 查询全部员工，返回 JSON 数组
     * GET http://localhost:8080/emp/list
     */
    @GetMapping("/list")
    @ResponseBody
    public List<Emp> list() {
        return empService.findAll();
    }

    /**
     * 按员工编号查询，返回 JSON 对象
     * GET http://localhost:8080/emp/7839
     */
    @GetMapping("/{empno}")
    @ResponseBody
    public Emp getByEmpno(@PathVariable("empno") Integer empno) {
        Emp emp = empService.findByEmpno(empno);
        if (emp == null) {
            throw new IllegalArgumentException("员工不存在，empno=" + empno);
        }
        return emp;
    }

    /**
     * 任务2：新增员工（update.html 表单提交，application/x-www-form-urlencoded）
     * POST http://localhost:8080/emp/add
     * 返回统一 JSON 结构：{code, msg, data}
     */
    @PostMapping("/add")
    @ResponseBody
    public Map<String, Object> add(Emp emp) {
        Emp saved = empService.add(emp);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("code", 200);
        result.put("msg", "新增成功");
        result.put("data", saved);
        return result;
    }

    /**
     * 任务4：PUT 请求修改员工信息
     * PUT http://localhost:8080/emp/update
     * 请求体 JSON 中必须携带 empno，可选携带 ename/mgr/job/hiredate/sal/comm/deptno，
     * 仅更新传入的字段；@ResponseBody 将返回对象序列化为 JSON，data 为修改后的最新数据。
     */
    @PutMapping("/update")
    @ResponseBody
    public Map<String, Object> update(@RequestBody Emp emp) {
        Emp updated = empService.update(emp);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("code", 200);
        result.put("msg", "修改成功");
        result.put("data", updated);
        return result;
    }
}