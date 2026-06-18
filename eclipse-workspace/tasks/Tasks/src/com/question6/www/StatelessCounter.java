package com.question6.www;

public class StatelessCounter {

    static void count() {
        System.out.println(Thread.currentThread().getStackTrace().length - 2);
        count();
    }

    public static void main(String[] args) {
        count();
    }
}
