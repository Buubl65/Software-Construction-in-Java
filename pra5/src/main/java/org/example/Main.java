package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println(TestWordAutomaton.recognize(String.join(" ", args)));
            return;
        }

        System.err.println("Введіть символи:");
        Scanner input = new Scanner(System.in);
        String line = input.hasNextLine() ? input.nextLine() : "";
        System.out.println(TestWordAutomaton.recognize(line));
    }
}
