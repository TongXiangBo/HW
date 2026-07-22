package com.sinosoft.ciri.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sinosoft.ciri.mapper.dto.CloudSysEnvVo;
import org.springframework.stereotype.Repository;

//@Mapper
@Repository
//public interface TestDao extends BaseMapper<CloudSysUserVo> {
//public interface TestDao extends BaseMapper<User> {
public interface TestMapper extends BaseMapper<CloudSysEnvVo> {
}
