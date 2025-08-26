package com.nt.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nt.service.EmpService;
import com.nt.service.EmpServiceImpl;

import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@Configuration  //source of spring bean
public class SpringConfig {
	
	@Bean
	public Docket demo() {
		Docket d=new Docket(DocumentationType.SWAGGER_2);
		return d;
	}
	
	@Bean
	public EmpService test() {
		EmpServiceImpl impl=new EmpServiceImpl();
		return impl;
	}
}
