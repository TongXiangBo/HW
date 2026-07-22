package com.sinosoft.ciri.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sinosoft.ciri.mapper.TestMapper;
import com.sinosoft.ciri.mapper.dto.CloudSysEnvVo;
import com.sinosoft.ciri.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestServiceImpl implements TestService {
    @Autowired
    TestMapper testMapper;
    @Override
    public String testService() {
        QueryWrapper<CloudSysEnvVo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("env_code","int");
        List<CloudSysEnvVo> cloudSysUserVos = testMapper.selectList(queryWrapper);
        System.out.println("cloudSysUserVos.toString() = " + cloudSysUserVos.toString());
        return "hello world !";
    }
}
