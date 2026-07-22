/*
package com.sinosoft.ciri.common.db;

import com.sinosig.saab.db.base.BaseDsConfig;
import com.sinosig.saab.prop.DataSourcePropBase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.Resource;
import javax.sql.DataSource;

*/
/**
 * 数据源配置
 * 
 * @author yangqinghua-phq
 * @version 2021年7月7日
 *//*

@Configuration
public class DataSourceConfig extends BaseDsConfig {

	@Resource(name = "portalDSProp")
	private DataSourcePropBase portalDSProp;

	@Bean(name = "portalDataSource")
	public DataSource portalDataSource() throws Exception {
		DataSource ds = createDataSource(portalDSProp);
		return ds;
	}
}*/
