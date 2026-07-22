package com.sinosoft.ciri.mapper.dto;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user") // 对应数据库表名
public class User {
    private Long id;
    private String name;
    private Integer age;
}