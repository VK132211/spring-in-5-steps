package com.vinay.spring.basics.spring_in_5_steps.basic;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class BinarySearchImpl {
    private Logger logger= LoggerFactory.getLogger(this.getClass());
//    public void setSortAlgorithm(SortAlgorithm sortAlgorithm) {
//        this.sortAlgorithm = sortAlgorithm;
//    }
    // types of injections
    //constructor
    //setter
    //no constructor or setter

    @Autowired
    @Qualifier("quick")
    private SortAlgorithm sortAlgorithm;
// naming
//    @Autowired
//    private SortAlgorithm bubbleSortAlgorithm;

//    public BinarySearchImpl(SortAlgorithm sortAlgorithm) {
//        super();
//        this.sortAlgorithm = sortAlgorithm;
//    }

    public int binarySearch(int[] numbers, int numberToSearch){
        int[] sortedNumbers = sortAlgorithm.sort(numbers);
        System.out.println(sortAlgorithm);
        //naming
//        int[] sortedNumbers = bubbleSortAlgorithm.sort(numbers);
//        System.out.println(bubbleSortAlgorithm);
        return 3;
    }

    @PostConstruct()
    public void postConstruct()
    {
        logger.info("postConstruct");
    }

    @PreDestroy()
    public void preDestroy(){
        logger.info("preDestroy");
    }


}
