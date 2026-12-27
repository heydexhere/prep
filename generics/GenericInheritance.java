package generics;

class BasePrint<T> {
    T value;

    public T getPrintValue() {
        return value;
    }

    public void setPrintValue(T value) {
        this.value = value;
    }
}

// Non generic class must declare type here only
class ColourPrintNonGeneric extends BasePrint<String> {
}

/*
 * Generic class can have this generic only and declare type at time of object
 * creation
 */
class ColourPrintGeneric<T> extends BasePrint<T> {
}

public class GenericInheritance {
    public static void main(String[] args) {
        // Type declared already when extending parent class
        ColourPrintNonGeneric obj1 = new ColourPrintNonGeneric();
        // Type declared at time of object creation
        ColourPrintGeneric<String> obj2 = new ColourPrintGeneric<>();
    }

}
