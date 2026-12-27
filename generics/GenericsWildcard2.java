/*
GenericsWildcard2 — Wildcards with Lists + Wildcard vs Generic Method + Type Erasure

1. List Invariance & Wildcards:
   - Even though Bus extends Vehicle, List<Bus> is NOT a child of List<Vehicle>.
   - Upper Bounded (List<? extends Vehicle>): Read-only (cannot add), accepts Vehicle & subclasses like bus car.
   - Lower Bounded (List<? super Vehicle>):   Safe to add Vehicle/Bus/Car, accepts Vehicle & superclasses.
   - Unbounded     (List<?>):                 Accepts any List (read as Object).

2. Wildcard (<? extends ...>) vs Generic Method (<T extends ...>):
   - Wildcard lets TWO parameters be DIFFERENT types (e.g., List<Integer> & List<Float>).
   - Generic method <T extends Number> locks BOTH parameters to the EXACT SAME type T.
   - Wildcards support 'super'; generic type parameters (<T>) do NOT.

3. Type Erasure (Compile-time -> Bytecode):
   - Generics only exist at compile time.
   - Compiler checks types, then erases them so older JVMs can run the bytecode:
       - Unbounded <T>           -> replaced with Object
       - Bounded <T extends Num> -> replaced with Num
   - Compiler inserts type casts automatically where needed.
   - Side effects:
       - No primitives: List<int> is a compile error (use Integer).
       - Cannot do 'new T()' or 'obj instanceof List<String>'.
       - At runtime, Box<String> and Box<Integer> share the exact same class.
*/

package generics;

import java.util.ArrayList;
import java.util.List;

class Vehicle {
}

class Bus extends Vehicle {
}

class Car extends Vehicle {
}

class WildcardListHelper {
    // 1. Upper Bounded: accepts List<Vehicle>, List<Bus>, List<Car>
    void printVehicles(List<? extends Vehicle> list) {
        // list.add(new Bus()); // COMPILE ERROR: compiler doesn't know if list is
        // List<Car> or List<Bus>
        System.out.println("Upper bounded list size: " + list.size());
    }

    // 2. Lower Bounded: accepts List<Vehicle>, List<Object>
    void addBus(List<? super Vehicle> list) {
        list.add(new Bus()); // SAFE: list holds Vehicle or a superclass
        System.out.println("Lower bounded added Bus. New size: " + list.size());
    }

    // 3. Unbounded: accepts any List
    void printAny(List<?> list) {
        System.out.println("Unbounded list size: " + list.size());
    }

    // Wildcard: source and dest CAN be DIFFERENT subtypes
    void computeWildcard(List<? extends Number> source, List<? extends Number> dest) {
        System.out.println("Wildcard OK: different Number lists accepted");
    }

    // Generic method: source and dest MUST be the EXACT SAME type T
    <T extends Number> void computeGeneric(List<T> source, List<T> dest) {
        System.out.println("Generic OK: same Number list type accepted");
    }
}

// Type Erasure demo: in bytecode, 'T value' becomes 'Object value'
class ErasedBox<T> {
    T value;

    ErasedBox(T value) {
        this.value = value;
    }
}

public class GenericsWildcard2 {
    public static void main(String[] args) {
        // --- 1. Wildcards with Lists ---
        List<Vehicle> vehicleList = new ArrayList<>();
        List<Bus> busList = new ArrayList<>();
        List<Object> objectList = new ArrayList<>();

        // vehicleList = busList; // COMPILE ERROR: List<Bus> is NOT a subtype of
        // List<Vehicle>

        WildcardListHelper helper = new WildcardListHelper();
        helper.printVehicles(vehicleList);
        helper.printVehicles(busList);
        helper.addBus(vehicleList);
        helper.addBus(objectList);
        helper.printAny(busList);

        // --- 2. Wildcard vs Generic Method ---
        List<Integer> intList = new ArrayList<>();
        List<Float> floatList = new ArrayList<>();

        helper.computeWildcard(intList, floatList); // OK: different types
        // helper.computeGeneric(intList, floatList); // COMPILE ERROR: T must match
        // both
        helper.computeGeneric(intList, intList); // OK: same type

        // --- 3. Type Erasure Proof at Runtime ---
        ErasedBox<String> strBox = new ErasedBox<>("Hello");
        ErasedBox<Integer> intBox = new ErasedBox<>(100);

        System.out.println("Same class after type erasure? " + (strBox.getClass() == intBox.getClass()));
    }
}