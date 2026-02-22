package com.yurii.pavlenko;

import java.util.Scanner;

/**
 * Processes string commands to control robot behavior via switch statement.
 */
public class Solution {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        // Prompt for command input
        System.out.println("Enter command (start, stop, exit):");
        String command = console.nextLine().trim();

        // Process command using string-based switch
        switch (command) {
            case "start":
                System.out.println("Starting...");
                break;
            case "stop":
                System.out.println("Stopping...");
                break;
            case "exit":
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Unknown command");
                break;
        }

        console.close();
    }
}