package com.vinay.spring.basics.spring_in_5_steps;

import com.vinay.spring.basics.spring_in_5_steps.basic.BinarySearchImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringIn5StepsBasicApplication {
	// what are beans? @Component
	// what are the dependencies of a bean? @Autowired
	// where to search for beans? => no need. @ComponentScan
	public static void main(String[] args) {
//		BinarySearchImpl binarySearch = new BinarySearchImpl(new QuickSortAlgorithm());
		ApplicationContext applicationContext=SpringApplication.run(SpringIn5StepsBasicApplication.class, args);
		BinarySearchImpl binarySearch = applicationContext.getBean(BinarySearchImpl.class);
//		BinarySearchImpl binarySearch1 = applicationContext.getBean(BinarySearchImpl.class);
//		System.out.println(binarySearch);
//		System.out.println(binarySearch1);
//		Singleton scope:One instance per spring context
//		com.vinay.spring.basics.spring_in_5_steps.BinarySearchImpl@bae47a0
//      com.vinay.spring.basics.spring_in_5_steps.BinarySearchImpl@bae47a0
//		Prototype scope: new bean whenever requested
//		com.vinay.spring.basics.spring_in_5_steps.BinarySearchImpl@d71adc2
//		com.vinay.spring.basics.spring_in_5_steps.BinarySearchImpl@3add81c4

		int result=binarySearch.binarySearch(new int[]{12,4,6},3);
		System.out.println(result);

	}

}
