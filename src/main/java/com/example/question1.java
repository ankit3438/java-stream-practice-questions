package com.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.PrimitiveIterator;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class question1 {

    public static void main(String[] args) {

        List<Integer> temp= Arrays.asList(5,3,1,1,3,2,5,4);
        List<Integer> temp2= Arrays.asList(5,3,1,2,5,4);

        //remove duplicate --> sort in descending order

        List<Integer> ans= temp.stream().distinct().sorted(Collections.reverseOrder()).collect(Collectors.toList());

        System.err.println(ans);

        //odd numbers --> sqare of them

        List<Integer> ans2 = temp.stream().filter(x->x%2!=0).map(x->x*x).collect(Collectors.toList());
        System.err.println(ans2);


        // 2nd and 3rd element form the list

        List<Integer> ans3 =temp.stream().skip(1).limit(2).collect(Collectors.toList());
        System.err.println(ans3);

        //2nd highest number form the list

        int n=temp.stream().distinct().sorted(Collections.reverseOrder()).skip(1).findFirst().orElse(0);
        System.err.println(n);

        //list of integer divide it into even and odd

        Map<Boolean, List<Integer>> ans4= temp.stream().collect(Collectors.partitioningBy(x->x%2==0));
        System.err.println(ans4);

        //Frequency of each number in the list
        Map<Integer,Long> ans5 = temp.stream().collect(Collectors.groupingBy(x->x,Collectors.counting()));
        System.err.println(ans5);

        //find the common element form the two list
        List<Integer> ans6=temp.stream().filter(num->temp2.contains(num)).collect(Collectors.toList());
        System.err.println(ans6);


    }

}
