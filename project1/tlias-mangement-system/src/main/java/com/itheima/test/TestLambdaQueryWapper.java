package com.itheima.test;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Emp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * lambda方式查询
 */
@SpringBootTest
public class TestLambdaQueryWapper {
    @Autowired
    private EmpMapper empMapper;

    // 查询姓名中包含“李”且薪资大于等于5000的员工的 id, name, phone, salary字段
    @Test
    public void query(){
        //1.构建条件构造器
        LambdaQueryWrapper<Emp> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.like(Emp::getName,"李")
                .ge(Emp::getSalary,5000)
                .select(Emp::getId,Emp::getName,Emp::getPhone,Emp::getSalary);
        List<Emp> emps = empMapper.selectList(lambdaQueryWrapper);
        emps.forEach(System.out::println);
    }
}
