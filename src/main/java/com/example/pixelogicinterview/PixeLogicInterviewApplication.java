package com.example.pixelogicinterview;

import algorithms.Algorithms;
import algorithms.oop.Parent;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

@SpringBootApplication
public class PixeLogicInterviewApplication {

    public static void main(String[] args) {

        Algorithms algorithms = new Algorithms();
        /*ArrayList<Integer> list = new ArrayList<>();
        list.add(50);
        list.add(60);
        list.add(100);
        list.add(40);
        list.add(50);
        list.add(30);
        list.add(70);
        list.add(90);
        //algorithms.findBigestTwoNumbers(list);
        //algorithms.sum();

        //widding
        //Parent p = new Parent();

        //narrowing
        //Parent p1 = p;
*/
        algorithms.compressCahr("aaccbbaa");
        String[] input = {"geeksforgeeks", "geeks", "geeks", "geezerks"};
        System.out.println( "The longest Common Prefix is : " +
                longestCommonPrefix(input));

        SpringApplication.run(PixeLogicInterviewApplication.class, args);
    }

    public static String longestCommonPrefix(String[] a)
    {
        int size = a.length;

        /* if size is 0, return empty string */
        if (size == 0)
            return "";

        if (size == 1)
            return a[0];

        /* sort the array of strings */
        Arrays.sort(a);
        //Arrays.sort(a, Collections.reverseOrder());
        /* find the minimum length from first and last string */
        //int end = Math.min(a[0].length(), a[size-1].length());
        int end =a[0].length();
        /* find the common prefix between the first and
           last string */
        int i = 0;
        while (i < end && a[0].charAt(i) == a[size-1].charAt(i) )
            i++;

        String pre = a[0].substring(0, i);
        return pre;
    }

}
