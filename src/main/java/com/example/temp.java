package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class temp {

    public static void main(String[] args) {
        // List<Integer> numbers = Arrays.asList(10, 15, 8, 49, 25, 98, 32);

        // List<Integer> temp = numbers.stream().map(x->String.valueOf(x)).filter(x->x.startsWith("1")).map(x->Integer.parseInt(x)).collect(Collectors.toList());

        // System.out.println(temp);

        List<Integer> temp = Arrays.asList(1,2,3,4,5,6,7,8);

        Optional<Integer> ans= temp.stream().sorted((a,b)->b-a).skip(1).findFirst();

        System.err.println(ans.get());
       
    }
}
