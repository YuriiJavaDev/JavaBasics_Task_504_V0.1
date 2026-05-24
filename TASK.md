### Imagine you're a playwright exploring how the different **voices** in your program present themselves. There's a primary **narrator** (your main class, Main), who has their own name. But occasionally, a mysterious **anonymous** character appears on stage, also named and speaking for themselves. Then, the narrator might offer a quick **thought**. You need to understand how each character says "I" and whose name they're saying.

#### - Create a Main class and declare a string variable named name in it, assigning it the value "Main." Inside the class's special test() method, do the following:

#### - Imagine you're creating that mysterious **anonymous** character using an anonymous class that implements Runnable. This character will also have a name variable, but with the value "Anonymous." When this character "speaks" (that is, when their run() method is executed), they should print this.name to the screen.

#### - Immediately after this, let the **narrator** express a quick **thought** using a Runnable lambda expression. When this "thought" is "spoken" (run() is executed), it should also print this.name.

#### - Call run() sequentially on both created objects and carefully observe whose name is spoken in each case. **Expected result:** first "Anonymous", then "Main".

```java
public class Main {
    // Name of the "narrator" — an object of class Main
    String name = "Main";

    // In this method, we demonstrate the difference between an anonymous class and a lambda.
    void test() {
        // 1) An anonymous class with its own name field
        
        // 2) Lambda expression: here, this is the outer Main object
        
        // Sequential call: first the anonymous class, then the lambda

    }

    public static void main(String[] args) {
        // Create a Main object and run the demonstration
        new Main().test();
    }
}
```
