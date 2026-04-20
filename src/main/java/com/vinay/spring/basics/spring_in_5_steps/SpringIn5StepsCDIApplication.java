package com.vinay.spring.basics.spring_in_5_steps;

import com.vinay.spring.basics.componentscan.ComponentDAO;
import com.vinay.spring.basics.spring_in_5_steps.cdi.SomeCDIBusiness;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.vinay.spring.basics.spring_in_5_steps.cdi")
//Check that the package com.vinay.spring.basics.spring_in_5_steps.cdi is a sub-package of where your main method class resides.
public class SpringIn5StepsCDIApplication {
	private static Logger LOGGER = LoggerFactory.getLogger(SpringIn5StepsCDIApplication.class);
	public static void main(String[] args) {
		ApplicationContext applicationContext=SpringApplication.run(SpringIn5StepsCDIApplication.class, args);
		SomeCDIBusiness someCDIBusiness = applicationContext.getBean(SomeCDIBusiness.class);

		LOGGER.info("{}",someCDIBusiness);
		LOGGER.info("{}",someCDIBusiness.getSomeCDIDAO());

	}

}
