package com.itheima.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
//当实体类名称和数据库表的名称没有对应的时候,可以使用@TableName来完成表名称的映射
//@TableName("tb_dept")
public class Dept {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
    private String name;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
    //允许实体类中出现多余的字段并一定要和数据库表中的字段进行对应
    @TableField(exist = false)
    private String address;
}