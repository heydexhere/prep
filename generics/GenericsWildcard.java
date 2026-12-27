/*
Wildcard (?) represents an unknown type.
It is used when creating references or writing method parameters for already-defined generic classes.

3 types of wildcards:
1. Upper Bounded: <? extends Number> -> Accepts Number or its subclasses (Integer, Double, etc.)
2. Lower Bounded: <? super Integer>  -> Accepts Integer or its superclasses (Number, Object)
3. Unbounded:     <?>                -> Accepts ANY type (read-only as Object)
*/
package generics;

class NumberClass<T> {
    T value;

    NumberClass(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

public class GenericsWildcard {
    public static void main(String[] args) {
        // 1. Upper Bounded Wildcard: Number or any subclass of Number
        NumberClass<? extends Number> num1 = new NumberClass<>(10);
        NumberClass<? extends Number> num2 = new NumberClass<>(10.0);
        // Compilation error below as String is not a number
        // NumberClass<? extends Number> num3 = new NumberClass<>("abcd");
        System.out.println("Upper bound wildcard " + num1.getValue() + ", " + num2.getValue());

        // 2. Lower Bounded Wildcard: Integer or any superclass of Integer (Number,
        // Object)
        NumberClass<? super Integer> sup1 = new NumberClass<>(20);
        NumberClass<? super Integer> sup2 = new NumberClass<>(20.5);
        NumberClass<? super Integer> sup3 = new NumberClass<>("Hello");
        /*
         * Now what is happening here? since we left the <> empty, JAVA thinks if there
         * is any super class of Integer which can hold "Hello" and yes there is, the
         * Object class, so here "Hello" belong to the object class.
         * NumberClass<? super Integer> sup3 = new NumberClass<Object>("Hello");
         * (same thing)
         */
        // If we do this, it will cause a compilation error:
        // NumberClass<? super Integer> sup4 = new NumberClass<String>("Hello");
        System.out.println("Lowe bound wildcard " + sup1.getValue() + ", " + sup2.getValue() + ", " + sup3.getValue());

        // 3. Unbounded Wildcard: Accepts literally any type
        NumberClass<?> any1 = new NumberClass<>(100);
        NumberClass<?> any2 = new NumberClass<>("Text");
        // Below line will cause compilation issue since any2 value is not of type
        // String
        // String any2Val = any2.getValue();
        // any value is of type Object
        Object any2Val = any2.getValue();
        System.out.println("Unbounded wildcard " + any1.getValue() + ", " + any2Val);

    }
}
