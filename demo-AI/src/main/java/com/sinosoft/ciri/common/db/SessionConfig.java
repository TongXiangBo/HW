/*
package com.sinosoft.ciri.common.db;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.spring.MybatisSqlSessionFactoryBean;
import com.sinosig.saab.auth.db.interceptor.ComPowerInterceptor;
import com.sinosig.saab.db.base.BaseSessionConfig;
import com.sinosig.saab.prop.MyBatisMapperProp;
import jakarta.annotation.Resource;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.interceptor.TransactionInterceptor;

import javax.sql.DataSource;

*/
/**
 * 数据源会话配置
 * 
 * @author yangqinghua-phq
 * @version 2021年7月7日
 *//*

@Configuration
@EnableAspectJAutoProxy(proxyTargetClass = true, exposeProxy = true)
@MapperScan(basePackages = "com.sinosig.cloud.gatemgmt.manage.model", sqlSessionTemplateRef = "portalSessionTemplate")
public class SessionConfig extends BaseSessionConfig {

	@Autowired
	private MyBatisMapperProp myBatisMapperProp;

	@Resource(name = "portalTXManager")
	private PlatformTransactionManager portalTXManager;

	// 配置会话工厂
	@Bean(name = "portalSessionFactory")
	public MybatisSqlSessionFactoryBean portalSessionFactory(@Qualifier("portalDataSource") DataSource dataSource,
			ComPowerInterceptor comPowerInterceptor) throws Exception {
		return createSqlSessionFactory(dataSource, myBatisMapperProp.getTypeAliasesPackage(),
		//		myBatisMapperProp.getMapperLocations(), new Interceptor[] { comPowerInterceptor }, DbType.ORACLE);
				myBatisMapperProp.getMapperLocations(), new Interceptor[] { comPowerInterceptor }, DbType.MYSQL);
	}

	// 配置会话模板
	@Bean(name = "portalSessionTemplate")
	public SqlSessionTemplate portalSessionTemplate(
			@Qualifier("portalSessionFactory") SqlSessionFactory sqlSessionFactory) {
		return new SqlSessionTemplate(sqlSessionFactory);
	}

	// 配置事务管理器
	@Bean(name = "portalTXManager")
	public DataSourceTransactionManager portalTXManager(
			@Qualifier(value = "portalDataSource") DataSource dataSource) throws Exception {
		return new DataSourceTransactionManager(dataSource);
	}

	// 配置事务传播特性
	@Bean(name = "portalTxAdvice")
	public TransactionInterceptor portalTxAdvice() {
		return new TransactionInterceptor(portalTXManager, createTransactionalMethodInterceptor("tx"));
	}
}*/
