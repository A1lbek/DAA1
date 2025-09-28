package org.example;

import cli.ExperimentRunner;

public class Main {
    public static void main(String[] args) {
        int n = 10000; // default
        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid input, using default n=" + n);
            }
        }

        ExperimentRunner runner = new ExperimentRunner(n);
        runner.runAll();
    }
}
