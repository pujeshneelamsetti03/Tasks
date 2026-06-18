package com.question10.www;

import java.util.function.Function;

public class StatelessLambdaEngine {

    public static void main(String[] args) {

        Function<Integer, Integer> engine =
                StatelessLambdaEngine::process;

        run(engine, 1, 20);
    }

    static void run(Function<Integer, Integer> engine, int start, int limit) {

        if (start > limit) return;

        System.out.println(engine.apply(start));

        run(engine, start + 1, limit);
    }

    static int process(int n) {

        return (n << 1) ^ (n >>> 1);
    }
}