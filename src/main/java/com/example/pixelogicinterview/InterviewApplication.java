package com.example.pixelogicinterview;

import algorithms.Algorithms;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.*;

@SpringBootApplication
public class InterviewApplication {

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
        /*algorithms.compressCahr("aaccbbaa");
        String[] input = {"geeksforgeeks", "geeks", "geeks", "geezerks"};
        System.out.println( "The longest Common Prefix is : " +
                longestCommonPrefix(input));*/
        System.out.println( "The map : " +
                check());
        SpringApplication.run(InterviewApplication.class, args);
    }
    public static Map<String, Integer> check(){

        Map<String, Integer> ou = new HashMap<>();
        ou.put("ahmed",10);
        ou.put("mohmaed",10);
        ou.put("mohmaed",10);

        return ou;
    }




}
