package com.question1.www;

public class PointerForger {
    private static int countdepth = 0;
    public static void increment() {
    	countdepth++;
    }
    public static void decrement() {
    	countdepth--;
    }
    public static int trackDepth() {
        return countdepth;
    }
    static void methodA() {
    	increment();
        System.out.println("From Method A = " + trackDepth());//2
        methodB();
        decrement();
        System.out.println("From Method A dec= "+ trackDepth());
    }
    static void methodB() {
    	increment();
        System.out.println("From Method B = " + trackDepth());//3
        methodC();
        decrement();
        System.out.println("From Method B dec= "+ trackDepth());
    }
    static void methodC() {
    	increment();
        System.out.println("From Method C Inc= " + trackDepth());//4
        decrement();
        System.out.println("From Method C dec= "+ trackDepth());
    }
    public static void main(String[] args) {
    	increment();
        System.out.println("From Main  = " + trackDepth());//1
        methodA();
        decrement();
        System.out.println("From Method Main dec= "+ trackDepth());
    }
}