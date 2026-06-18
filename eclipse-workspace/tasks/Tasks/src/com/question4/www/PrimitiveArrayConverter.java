package com.question4.www;

public class PrimitiveArrayConverter {

    public static void main(String[] args) {

        int[] raw = {
                0x3F800000, //IEEE-754 floating-point format bit patterns.  1.0
                0x40000000,
                0x40400000 
        };
//        float x= (float)0x3F800000;
//        System.out.println(x);
        

        for (int bits : raw) {
            float value = Float.intBitsToFloat(bits);
            System.out.println(value);
        }
    }
}
