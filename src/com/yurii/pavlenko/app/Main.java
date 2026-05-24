package com.yurii.pavlenko.app;

/**
 * Orchestrator demonstrating the crucial scope difference of 'this' between anonymous classes and lambdas.
 */
public class Main {

    public static void main(String[] args) {
        new Main().test();
    }

    // Name of the "narrator" — an instance level field
    String name = "Main";

    /**
     * Executes the comparison between anonymous class scope and lambda scope environments.
     */
    void test() {
        // An anonymous class establishes its own explicit scope block and state fields
        Runnable anonymousCharacter = new Runnable() {
            String name = "Anonymous";

            @Override
            public void run() {
                // 'this' refers to this anonymous inner class instance
                System.out.println(this.name);
            }
        };

        // A lambda expression does not introduce a new scope; it retains the outer lexical scope
        Runnable lambdaThought = () -> {
            // 'this' refers directly to the enclosing Main class object instance
            System.out.println(this.name);
        };

        System.out.println("=== Theatrical Scoping Demonstration ===");
        anonymousCharacter.run();
        lambdaThought.run();
    }
}