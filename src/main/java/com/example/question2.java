package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class question2 {

    public static void main(String[] args) {

        List<String> temp =Arrays.asList("hello", "ankitj", "jha");

        Optional<String> ans= temp.stream().max((a,b)->a.length()-b.length());
        System.err.println(ans);
    }

}
