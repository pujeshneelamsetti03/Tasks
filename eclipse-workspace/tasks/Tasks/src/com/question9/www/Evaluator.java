package com.question9.www;

public class Evaluator {
    static int add(int a, int b) {
        while (b != 0) {
            int carry = a & b;
            a = a ^ b;
            b = carry << 1;
        }
        return a;
    }
    static int sub(int a, int b) {
        while (b != 0) {
            int borrow = (~a) & b;
            a = a ^ b;
            b = borrow << 1;
        }
        return a;
    }
    static int mul(int a, int b) {
        int res = 0;
        while (b != 0) {
            if ((b & 1) != 0)
                res = add(res, a);
            a <<= 1;
            b >>= 1;
        }
        return res;
    }

    static int div(int a, int b) {
        int q = 0;
        int temp = 0;

        for (int i = 31; i >= 0; i--) {
            if (temp + (b << i) <= a) {
                temp = add(temp, b << i);
                q |= (1 << i);
            }
        }
        return q;
    }

    static int evaluate(String s) {

        int n = s.length();

        int result = 0;
        int last = 0;
        char op = '+';

        int i = 0;

        while (i < n) {

            char c = s.charAt(i);

            int num = c - '0';
            i++;

            if (op == '+') {
                result = add(result, num);
                last = num;
            } 
            else if (op == '-') {
                result = sub(result, num);
                last = num;
            } 
            else if (op == '*') {
                result = sub(result, last);
                last = mul(last, num);
                result = add(result, last);
            } 
            else if (op == '/') {
                result = sub(result, last);
                last = div(last, num);
                result = add(result, last);
            }

            if (i < n) {
                op = s.charAt(i);
                i++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        String expr = "3+2*4-6/2";

        System.out.println(evaluate(expr));
    }
}
