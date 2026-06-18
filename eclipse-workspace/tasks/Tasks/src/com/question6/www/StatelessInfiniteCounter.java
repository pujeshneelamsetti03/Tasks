package com.question6.www;

public class StatelessInfiniteCounter {

	    public static void main(String[] args) {

	        long counter = 1;
	        while (true) {
	            if ((counter & 1) == 0)
	                System.out.println(counter + " is even");
	            else
	                System.out.println(counter + " is odd");
	            counter++;
	        }
	    }
	}
