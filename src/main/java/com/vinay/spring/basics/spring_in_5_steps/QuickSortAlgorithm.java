package com.vinay.spring.basics.spring_in_5_steps;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component @Primary
public class QuickSortAlgorithm implements SortAlgorithm {
    public int[] sort(int [] numbers){
        return numbers;
    }
}
