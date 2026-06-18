package com.question7.www;

class A {

    @Override
    public boolean equals(Object obj) {
        return obj instanceof B;
    }
}

class B {

    @Override
    public boolean equals(Object obj) {
        return false;
    }
}

public class Main {
    public static void main(String[] args) {

        A objectA = new A();
        B objectB = new B();

        System.out.println(objectA.equals(objectB));
        System.out.println(objectB.equals(objectA));
    }
}