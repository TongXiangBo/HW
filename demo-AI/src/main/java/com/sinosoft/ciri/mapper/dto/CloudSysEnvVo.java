package com.sinosoft.ciri.mapper.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 系统环境信息表
 * </p>
 *
 *
 * @since 2021-07-27
 */
@TableName("cloud_sys_env")
public class CloudSysEnvVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 环境代码
     */
    @TableField("env_code")
    private String envCode;

    /**
     * 环境名称
     */
    @TableField("env_name")
    private String envName;

    /**
     * 创建时间
     */
    @TableField("gmt_create")
    private Date gmtCreate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String getEnvCode() {
        return envCode;
    }

    public void setEnvCode(String envCode) {
        this.envCode = envCode;
    }
    public String getEnvName() {
        return envName;
    }

    public void setEnvName(String envName) {
        this.envName = envName;
    }
    public Date getGmtCreate() {
        return gmtCreate;
    }

    public void setGmtCreate(Date gmtCreate) {
        this.gmtCreate = gmtCreate;
    }

    @Override
    public String toString() {
        return "CloudSysEnv{" +
            "id=" + id +
            ", envCode=" + envCode +
            ", envName=" + envName +
            ", gmtCreate=" + gmtCreate +
        "}";
    }
}
