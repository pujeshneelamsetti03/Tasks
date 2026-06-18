package com.question8.www;

public class GhostTracker {

    private static class VariableSnapshot {
        int value;

        VariableSnapshot(int value) {
            this.value = value;
        }
    }

    private static VariableSnapshot snapshot;

    static void method() {
        int x = 10;
        snapshot = new VariableSnapshot(x);
    }

    public static void main(String[] args) {
        method();

        System.out.println("Read: " + snapshot.value);

        snapshot.value = 99;

        System.out.println("Modified: " + snapshot.value);
    }
}
