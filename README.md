# Robot Control Interface (JavaBasics_Task_153_V0.1)

## 📖 Description
This project demonstrates the application of the `switch` statement for string comparisons. It simulates a basic command-line interface for a robot, where specific text inputs trigger corresponding actions, showcasing how to handle multiple logical branches efficiently.

## 📋 Requirements Compliance
- **Task**: Create a command processor for "start", "stop", and "exit".
- **Logic**:
    - "start" -> "Starting..."
    - "stop" -> "Stopping..."
    - "exit" -> "Exiting..."
    - Others -> "Unknown command"
- **Mechanism**: Use `Scanner.nextLine()` and `switch(String)`.

## 🚀 Architectural Stack
- Java 8+ (String support in switch requires Java 7+)

## 🏗️ Implementation Details
The `switch` statement compares the `command` string against defined cases. The use of `.trim()` during input collection ensures that accidental leading or trailing spaces do not cause a command mismatch. Each case is isolated with a `break` statement to ensure only the intended block is executed.

## 📋 Expected result
```text
Enter command (start, stop, exit):
start
Starting...
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Enter command (start, stop, exit):");
        String command = console.nextLine().trim();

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
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
