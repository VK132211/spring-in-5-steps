package com.vinay.spring.basics.spring_in_5_steps;

import com.vinay.spring.basics.spring_in_5_steps.basic.BinarySearchImpl;
import com.vinay.spring.basics.spring_in_5_steps.scope.PersonDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;

@SpringBootApplication
public class SpringIn5StepsScopeApplication {
	private static Logger LOGGER = LoggerFactory.getLogger(SpringIn5StepsScopeApplication.class);
	public static void main(String[] args) {
		ApplicationContext applicationContext=SpringApplication.run(SpringIn5StepsScopeApplication.class, args);
		PersonDAO personDAO = applicationContext.getBean(PersonDAO.class);
		PersonDAO personDAO2 = applicationContext.getBean(PersonDAO.class);

		LOGGER.info("{}",personDAO);
		LOGGER.info("{}",personDAO.getJdbConnection());

		LOGGER.info("{}",personDAO2);
		LOGGER.info("{}",personDAO2.getJdbConnection());

//@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE,proxyMode = ScopedProxyMode.TARGET_CLASS)
//com.vinay.spring.basics.spring_in_5_steps.scope.PersonDAO@3d7cc3cb
//com.vinay.spring.basics.spring_in_5_steps.scope.JdbcConnection@3e6f3bae
//com.vinay.spring.basics.spring_in_5_steps.scope.PersonDAO@3d7cc3cb
//com.vinay.spring.basics.spring_in_5_steps.scope.JdbcConnection@12477988

	}

}
