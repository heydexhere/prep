/*
 * THE DIAMOND PROBLEM IN JAVA
 * 
 * Why does Java not allow a class to extend multiple classes?
 * Why can a class implement multiple interfaces instead?
 * How does Java handle default method conflicts in interfaces?
 * 
 * Also contains: Why Interfaces (even with Java 8 default methods) DO NOT replace Abstract Classes.
 * 
 * This file serves as a reference for interviews to explain these concepts clearly.
 */

// =========================================================================
// 1. WHY MULTIPLE CLASS INHERITANCE IS FORBIDDEN (The Class Diamond Problem)
// =========================================================================

class SuperClass {
    void show() {
        System.out.println("SuperClass implementation");
    }
}

class LeftClass extends SuperClass {
    @Override
    void show() {
        System.out.println("LeftClass implementation");
    }
}

class RightClass extends SuperClass {
    @Override
    void show() {
        System.out.println("RightClass implementation");
    }
}

/*
 * UNCOMMENTING THE BELOW CODE WILL CAUSE A COMPILE-TIME ERROR:
 * Java does not support multiple class inheritance.
 * 
 * class DerivedClass extends LeftClass, RightClass {
 * // If we call new DerivedClass().show(), which version should be called?
 * // LeftClass's show() or RightClass's show()?
 * // This ambiguity is the "Diamond Problem".
 * }
 */

// =========================================================================
// 2. INTERFACES AND THE DIAMOND PROBLEM (Java 8+ Default Methods)
// =========================================================================
// Since Java 8, interfaces can have 'default' methods with implementations.
// This re-introduced the Diamond Problem for interfaces. Let's see how Java
// handles it:

interface LeftInterface {
    default void greet() {
        System.out.println("Hello from LeftInterface");
    }
}

interface RightInterface {
    default void greet() {
        System.out.println("Hello from RightInterface");
    }
}

/*
 * If a class implements both interfaces, the compiler detects the ambiguity:
 * 
 * "class InterfaceDemo implements LeftInterface, RightInterface {}"
 * -> This would fail to compile with: "inherits unrelated defaults for greet()"
 * 
 * To fix this, Java FORCES the implementing class to override the conflicting
 * method.
 */
class ResolvedInterfaceDemo implements LeftInterface, RightInterface {

    // Resolving the ambiguity by overriding the method
    @Override
    public void greet() {
        // Option A: Provide a completely new implementation
        System.out.println("Hello from Resolved class");

        // Option B: Explicitly choose one of the parent interface implementations using
        // 'super'
        // LeftInterface.super.greet();
        // RightInterface.super.greet();
    }
}

// =========================================================================
// 3. INTERVIEW SPECIAL: Why default methods don't replace Abstract Classes
// =========================================================================
/*
 * Even though interfaces have default methods now, they DO NOT replace Abstract
 * Classes:
 * 
 * 1. STATE (Instance variables):
 * Interfaces cannot hold state (non-static instance variables). All variables
 * in interfaces are implicitly public static final. Abstract classes can have
 * normal private/protected/public instance variables.
 * 
 * 2. CONSTRUCTORS:
 * Interfaces cannot have constructors. Abstract classes can have constructors
 * to initialize state for subclasses.
 * 
 * 3. ENCAPSULATION:
 * Interfaces are public contracts (almost all members are implicitly public).
 * Abstract classes can enforce proper encapsulation using private/protected
 * modifiers.
 */

public class DiamondProblemDemo {
    public static void main(String[] args) {
        ResolvedInterfaceDemo demo = new ResolvedInterfaceDemo();
        demo.greet();
    }
}
