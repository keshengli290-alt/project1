package com.itheima.test;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Emp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * 测试条件构造器
 */
@SpringBootTest
public class TestQueryMapper {
    @Autowired
    private EmpMapper empMapper;

    @Test
    public void testQuery(){
        // 查询姓名中包含“李”且薪资大于等于5000的员工的 id, name, phone, salary字段
        //构建queryWapper构造器
        QueryWrapper<Emp> queryWrapper = new QueryWrapper<>();
        //1.包含姓李
        queryWrapper.like("name","李")
                //2.薪资大于5000
                .ge("salary",5000)
                .select("id","name","phone","salary");
        //调用mapper中的条件查询方法
        List<Emp> emps = empMapper.selectList(queryWrapper);
        emps.forEach(System.out::println);
    }
    //更新名为"李忠"的员工的薪水为9000
    //通过queryWapper来实现
    @Test
    public void updateQueryWapper(){
        //构建构造器
        Emp emp = new Emp();
        emp.setSalary(5000);
        QueryWrapper<Emp> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("name","李忠");
        //执行更新操作
        int count = empMapper.update(emp, queryWrapper);
        System.out.println(count);
    }
    //更新id为5, 6, 7的员工的薪水，加2000
    @Test
    public void update(){
        //通过updateWapper来实现功能
        UpdateWrapper<Emp> updateWrapper =new UpdateWrapper<>();
        //构建更新的条件
        updateWrapper.in("id",5,6,7)
                //将员工的薪水加2000
                .setSql("salary = salary+2000");
        empMapper.update(updateWrapper);
    }
}
