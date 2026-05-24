# Playwright Voices: Deep Scope & Context Analysis (JavaBasics_Task_504_V0.1)

## 📖 Description
Understanding the execution context of the `this` keyword is critical when shifting from classic Java structures to functional paradigms. This project maps out the behavioral dichotomy between **anonymous inner classes** and **lambda expressions**. We structure a theatrical play scenario where a primary `Main` narrator class and an inline anonymous character both attempt to resolve their own internal name properties via `this.name`. The project proves that an anonymous inner class introduces a new scope level, whereas a lambda expression remains structurally transparent and inherits the surrounding lexical scope.

## 📋 Requirements Compliance
- **Scope Isolation (Anonymous Inner Class)**: Explicitly defined an anonymous inner class where `this` addresses its own inner fields.
- **Lexical Scope Inheriting (Lambda)**: Designed a `Runnable` lambda expression where `this` implicitly references the outer `Main` instance.
- **Sequential Execution**: Maintained programmatic execution flow, printing the isolated scopes sequentially.

## 🚀 Architectural Stack
- Java 17+ (Object-Oriented Scope Rules, Functional Closures)

## 🏗️ Implementation Details
- **Main**: The primary orchestrator handling variable state and executing context evaluations.

## 📋 Expected result
```text
=== Theatrical Scoping Demonstration ===
Anonymous
Main
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_504/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── Main.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

public class Main {

    String name = "Main";

    void test() {
        Runnable anonymousCharacter = new Runnable() {
            String name = "Anonymous";

            @Override
            public void run() {
                System.out.println(this.name);
            }
        };

        Runnable lambdaThought = () -> {
            System.out.println(this.name);
        };

        System.out.println("=== Theatrical Scoping Demonstration ===");
        anonymousCharacter.run();
        lambdaThought.run();
    }

    public static void main(String[] args) {
        new Main().test();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
