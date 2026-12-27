/*
In JAVA Generics lets us write one class or method that works with different types like String or
Integer without using Object class and typecasting manually.
It is a compile time feature that catches wrong types early (instead of crashing at runtime with a 
ClassCastException). After checking the types, Java erases them back to Object (or the upper bound) 
in the bytecode—this is called Type Erasure.
Generic Class:
- Defined using <T> (can be any letter: T, E, K, V, etc.)
- Generic types can ONLY be non-primitive (use Integer, not int).
- Eliminates manual typecasting and gives compile-time type safety.
- We can create raw objects of generic classes but that defeats the whole purpose of generic classes
*/

package generics;

class Print<T> {
    T value;

    public T getPrintValue() {
        return value;
    }

    public void setPrintValue(T value) {
        this.value = value;
    }
}

// Multiple generic parameters
class Pair<K, V> {
    private K key;
    private V value;

    public void put(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public void display() {
        System.out.println("Key: " + key + ", Value: " + value);
    }
}

public class NewGenericClass {
    public static void main(String[] args) {
        Print<Integer> printObj1 = new Print<Integer>(); // new Print<>() is also valid
        printObj1.setPrintValue(1);

        // No type casting needed
        Integer printValue = printObj1.getPrintValue();
        if (printValue == 1) {
            System.out.println("Value is 1");
        }

        // Multiple types
        Pair<String, Integer> pairObj = new Pair<>();
        pairObj.put("hello", 1243);
        pairObj.display();

        /*
         * We can create raw object of generic class but then it becomes the same as old
         * Object class without any type safety
         */
        Print printObj = new Print();
        printObj.setPrintValue(123);
        printObj.setPrintValue("hello");
        // This is allowed which causes runtime exception(ClassCastException)
        Integer value = (Integer) printObj.getPrintValue();
    }
}