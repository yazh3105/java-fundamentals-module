/**
 * Lesson 1: Your first Java program and the compilation lifecycle.
 *
 * Compile : javac HelloWorld.java   -> produces HelloWorld.class (bytecode)
 * Run     : java HelloWorld         -> the JVM loads and executes the bytecode
 * Shortcut: java HelloWorld.java    -> compiles in memory and runs (Java 11+)
 */
public class HelloWorld {

    // Entry point: the JVM looks for exactly this signature.
    public static void main(String[] args) {
        System.out.println("Hello, Java!");

        // Peek at the runtime you are using (JVM/JRE/JDK in action).
        System.out.println("Java version : " + System.getProperty("java.version"));
        System.out.println("JVM name     : " + System.getProperty("java.vm.name"));
        System.out.println("OS           : " + System.getProperty("os.name"));
    }
}
