package com.itheima.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.DeptService;
import com.itheima.service.EmpExprService;
import com.itheima.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl extends ServiceImpl<EmpMapper,Emp> implements EmpService {

    //引入部门service的依赖
    @Autowired
    private DeptService deptService;
    @Autowired
    private EmpExprService empExprService;
    @Override
    public PageResult<Emp> findPage(EmpQueryParam param) {
        //1.构建分页查询对象page
        Page<Emp> page = Page.of(param.getPage(),param.getPageSize());
        //2.添加排序字段
        page.addOrder(OrderItem.desc("update_time"));
        //构建分页查询的条件:员工名称模糊查询、员工性别全匹配、员工的入职时间查询区间数据
        LambdaQueryWrapper<Emp> queryWrapper = new LambdaQueryWrapper<>();
        //构建查询条件
        queryWrapper.like(param.getName() != null && !param.getName().isEmpty(),Emp::getName,param.getName())
                .eq(param.getGender() != null,Emp::getGender,param.getGender())
                .between(param.getBegin() != null && param.getEnd() != null,Emp::getEntryDate,param.getBegin(),param.getEnd());

        //3.构建page对象
        page = page(page,queryWrapper);
        //4.要封装部门名称,需要将分页中的数据循环处理,将对应的部门名称手动封装到分页数据中
        List<Emp> emps = page.getRecords();
        //5.循环emps对象拿到每一个员工对应的部门id,通过部门id来查询部门名称再把部门名称封装到emp对象的deptName
        emps.forEach(e->{
            //1.根据部门id查询部门对象
            Dept dept = deptService.getById(e.getDeptId());
            //2.判断部门对象中是否为空
            if(dept !=null && !dept.getName().isEmpty()){
                e.setDeptName(dept.getName());
            }
        });
        return new PageResult<>(page.getTotal(),emps);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveEmp(Emp emp) {
        //1.将员工数据进行保存
        //手动设置创建时间和更新时间
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        //执行保存方法
        save(emp);
        //2.需要返回员工数据的id
        //3.循环员工数据的中工作经历
        List<EmpExpr> exprList = emp.getExprList();
        exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
        //4.并保存员工工作经历数据
        empExprService.saveBatch(exprList);
    }

    @Override
    public Emp findById(Integer id) {
        Emp emp = getById(id);
        //查询工作经历数据并设置到员工对象中
        emp.setExprList(empExprService.list(new LambdaQueryWrapper<EmpExpr>().eq(EmpExpr::getEmpId,id)));
        return emp;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEmp(Emp emp) {
        //1.先更新员工数据
        //设置更新时间
        emp.setUpdateTime(LocalDateTime.now());
        updateById(emp);
        //2.将员工数据中的工作经历的数据删除掉
        empExprService.remove(new LambdaQueryWrapper<EmpExpr>().eq(EmpExpr::getEmpId,emp.getId()));
        //3.再添加员工工作经历数据
        List<EmpExpr> exprList = emp.getExprList();
        if(exprList!=null&&!exprList.isEmpty()){
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
        }
        empExprService.saveBatch(exprList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeEmpByIds(List<Integer> ids) {
        //1.先删除员工数据
        removeBatchByIds(ids);
        //2.再删除工作经历的数据
        empExprService.remove(new LambdaQueryWrapper<EmpExpr>().in(EmpExpr::getEmpId,ids));
    }
}
