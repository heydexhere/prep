/*
Bounded generics are used to restrict the type passed to generic classes.
Upper Bound - <T extends Number>
    This means the type parameter T can only be a number or a subclass of number like Integer, Float, Double, etc.
    Note that we can even have an interface here like <T extends interface1> still extends keyword is used
Multi Bound - <T extends ParentClass & Interface1 & Interface2>
    This means the generic class parameter used should extend ParentClass and also implement Interface1 and Interface2
    There can be only one ParentClass but multiple interfaces
*/

package generics;

// 1. Upper Bound: Restricts T to Number and its subclasses
class NumberPrinter<T extends Number> {
    T value;

    NumberPrinter(T value) {
        this.value = value;
    }

    void print() {
        // Because of the upper bound, we safely know T is a Number
        System.out.println("Upper Bound value: " + value + " (" + value.getClass().getSimpleName() + ")");
    }
}

// 2. Multi Bound setup
class ParentClass {
    void parentMsg() {
        System.out.print("From ParentClass");
    }
}

interface Interface1 {
}

interface Interface2 {
}

// Satisfies ALL bounds: extends ParentClass AND implements Interface1,
// Interface2
class ValidClass extends ParentClass implements Interface1, Interface2 {
}

// Does NOT satisfy ParentClass or Interface2 (used below to show compile error)
class InvalidClass implements Interface1 {
}

// ParentClass MUST be listed first, then interfaces
class MultiBoundPrinter<T extends ParentClass & Interface1 & Interface2> {
    T value;

    MultiBoundPrinter(T value) {
        this.value = value;
    }

    void print() {
        // Safe to call ParentClass methods because T is guaranteed to extend it
        value.parentMsg();
        System.out.println(" | Multi Bound accepted: " + value.getClass().getSimpleName());
    }
}

public class GenericsBounded {
    public static void main(String[] args) {
        // --- Upper Bound (10 passed to NumberPrinter constructor)
        NumberPrinter<Integer> intPrinter = new NumberPrinter<>(10);
        NumberPrinter<Double> doublePrinter = new NumberPrinter<>(5.5);
        intPrinter.print();
        doublePrinter.print();

        // NumberPrinter<String> strPrinter = new NumberPrinter<>("Hi");
        // COMPILE ERROR: String is not a subclass of Number

        // --- Multi Bound ---
        MultiBoundPrinter<ValidClass> validPrinter = new MultiBoundPrinter<>(new ValidClass());
        validPrinter.print();

        // MultiBoundPrinter<InvalidClass> invalidPrinter = new MultiBoundPrinter<>(new
        // InvalidClass());
        // COMPILE ERROR: InvalidClass does not extend ParentClass or implement
        // Interface2
    }
}
