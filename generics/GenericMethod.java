package generics;

/*
Generic Method:
Through this we can pass a generic parameter to a method
- Only the method is generic, not the whole class.
- Type parameter <T> goes BEFORE the return type.
- Scope of <T> is limited to that method only.
*/

class Bus {
}

class MethodPrint {
    public <T> void setValue(T obj) {
        System.out.println("class name is " + obj.getClass().getSimpleName());
    }
}

public class GenericMethod {
    public static void main(String[] args) {
        MethodPrint mp = new MethodPrint();
        mp.setValue(new Bus());
        mp.setValue("Hello");
        mp.setValue(42);
    }
}