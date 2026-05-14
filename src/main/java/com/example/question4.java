package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class question4 {

    public static void main(String[] args) {
        
        List<List<Integer>> temp= Arrays.asList(Arrays.asList(1,2,3),Arrays.asList(1,4,3),Arrays.asList(3,4,3));

        //flat the list and remove the duplicate.
        
        List<Integer> ans1=temp.stream().flatMap(nums->nums.stream()).distinct().collect(Collectors.toList());
        System.err.println(ans1);
    }

}
