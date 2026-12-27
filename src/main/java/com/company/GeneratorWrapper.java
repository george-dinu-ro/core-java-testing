package com.company;

public class GeneratorWrapper {

    public static class Generator {

        private static int COUNTER = 0;

        public static int generate() {
            return ++Generator.COUNTER;
        }
    }

    public int getNextInt() {
        return Generator.generate();
    }

}
