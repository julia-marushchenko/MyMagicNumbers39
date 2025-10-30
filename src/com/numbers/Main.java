 /**
 * Java program to find numbers dividable by 3.
 */

 package com.numbers;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


/**
 * com.numbers.Main class
 */
public class Main {

    // com.numbers.Main method to run java program
    public static void main(String[] args) {

        // Creating a LinkedList of numbers
        List<Integer> list = new ArrayList<>();

        for(int index = 0; index < 12; index++) {

            // Adding random elements to a list
            list.add(new Random().nextInt());

        }

        // Checking elements if they are dividable by 3

        for(int index = 0; index < list.size(); index++) {

            // Saving value of current element
            int value = list.get(index);

            // Condition
            if (value % 3 == 0){

                // Printing result to console
                System.out.println(value + " is dividable by 3.");

            } else {

                // Printing result to console
                System.out.println(value + " is not dividable by 3.");

            }
        }
    }
}