package com.itheima.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface EmpService extends IService<Emp> {

    PageResult<Emp> findPage(EmpQueryParam param);

    //自定义保存方法
    void saveEmp(Emp emp);
    //根据id查询员工信息和工作经历的数据
    Emp findById(Integer id);
    //更新员工数据
    void updateEmp(Emp emp);
    //批量删除
    void removeEmpByIds(List<Integer> ids);
}
