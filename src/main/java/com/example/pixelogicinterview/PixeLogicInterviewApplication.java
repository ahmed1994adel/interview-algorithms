package com.example.pixelogicinterview;

import algorithms.Algorithms;
import algorithms.oop.Parent;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;

@SpringBootApplication
public class PixeLogicInterviewApplication {

    public static void main(String[] args) {

        Algorithms algorithms = new Algorithms();
        ArrayList<Integer> list = new ArrayList<>();
        list.add(50);
        list.add(60);
        list.add(100);
        list.add(40);
        list.add(50);
        list.add(30);
        list.add(70);
        list.add(90);
        //algorithms.findBigestTwoNumbers(list);
        algorithms.compressCahr("aaccbbaa");
        //algorithms.sum();

        //widding
        //Parent p = new Parent();

        //narrowing
        //Parent p1 = p;



        SpringApplication.run(PixeLogicInterviewApplication.class, args);
    }

}
