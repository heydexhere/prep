/*
'this' keyword refers to the CURRENT object instance.
Main uses in Java:
1. Distinguish instance variables from local variables (shadowing)
2. Call another constructor in the same class: this(...) (must be the FIRST line)
3. Call a current class method: this.methodName() (optional, compiler adds it)
4. Pass the current object as an argument to another class/method
5. Return the current object for method chaining (Builder/fluent style)
6. Access the outer class instance from an inner class: OuterClass.this

Interview rules:
- Cannot use 'this()' and 'super()' together in the same constructor (both must be line 1)
- Cannot use 'this' in a static context (like main method or static block)
*/

class Printer {
    void print(Student s) {
        System.out.println("Printer received -> Name: " + s.name + ", Age: " + s.age);
    }
}

class Student {
    String name;
    int age;

    // Default constructor
    Student() {
        // USE 2: Constructor chaining (must be the FIRST line)
        this("Unknown", 0);
        System.out.println("Default constructor finished");
    }

    // Parameterized constructor
    Student(String name, int age) {
        // USE 1: Resolve variable shadowing (field vs parameter)
        this.name = name;
        this.age = age;
    }

    // USE 5: Return 'this' for method chaining
    Student setName(String name) {
        this.name = name;
        return this; // Simply returns the current object back, see method chaining in main method
    }

    Student setAge(int age) {
        this.age = age;
        return this;
    }

    void display() {
        // USE 3: Call current class method (optional, 'this.' is implicit)
        System.out.println("Student: " + this.name + ", Age: " + this.age);
    }

    void sendToPrinter(Printer printer) {
        // USE 4: Pass the current object to another class's method
        printer.print(this);
        /*
         * Here 'this' means we are giving the same object which is calling this
         * 'sendToPrinter' method to 'print' method of 'Printer' class
         */
    }

    void start() {
        this.display(); // Same as just calling display();
    }
}

public class ThisDemo {
    public static void main(String[] args) {
        // Triggers USE 2 (this(...)) and USE 1 (this.name = name)
        Student s1 = new Student();
        s1.start(); // Triggers USE 3

        System.out.println("*****Method Chaining*****");
        // Triggers USE 5 (return this)
        Student s2 = new Student().setName("Danish").setAge(28);
        /*
         * Code would look liek this below if method chaining was not there
         * Student s2 = new Student();
         * s2.setName("Danish");
         * s2.setAge(28);
         */
        s2.display();

        System.out.println("*****Passing 'this' as Argument*****");
        Printer printer = new Printer();
        // Triggers USE 4 (printer.print(this))
        s2.sendToPrinter(printer);
    }
}