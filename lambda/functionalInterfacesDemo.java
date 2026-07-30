package lambda;

import java.util.function.*;

public class functionalInterfacesDemo {

    public static void main(String[] args) {

        // 1. Consumer: Accepts one input, returns nothing (void)
        // (Note: Braces {} are optional for single-line statements, but required for multi-line)
        // Shorthand: Consumer<String> consumerObject = s -> System.out.println("i am printing - " + s);
        Consumer<String> consumerObject = (String s) -> System.out.println("i am printing - " + s);
        consumerObject.accept("hola");

        // 2. Supplier: Takes no inputs, returns a value
        Supplier<String> supplierObject = () -> "this will be returned by supplier";
        System.out.println(supplierObject.get());

        // 3. Function: Takes one input, returns a result
        // Shorthand: Function<Integer, String> functionObject = i -> { ... }
        Function<Integer, String> functionObject = (Integer i) -> {
            System.out.print("inside function interface apply function ");
            return i.toString();
        };
        System.out.println(functionObject.apply(1));

        // 4. Predicate: Takes one input, returns a boolean
        // Shorthand: Predicate<Integer> predicateObject = i -> i % 2 == 0;
        Predicate<Integer> predicateObject = (Integer i) -> (i % 2 == 0);
        System.out.println("Is 2 an even number - " + predicateObject.test(2));
    }
}