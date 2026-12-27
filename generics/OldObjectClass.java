/*
Before generics we used Object class which is by default extended for all classes in JAVA. 
Using Object let us work on any data type but it has its drawbacks as it allows type casting to happen 
without causing compile-time errors and does not check type safety
*/

package generics;

class PrintObject {
    Object value;

    public Object getPrintValue() {
        return value;
    }

    public void setPrintValue(Object value) {
        this.value = value;
    }
}

public class OldObjectClass {
    public static void main(String[] args) {
        PrintObject printObj = new PrintObject();
        printObj.setPrintValue(1);

        // We have to cast like this everytime
        int value = (int) printObj.getPrintValue();
        System.out.println(value);

        // Object lets us do this too without any issues now printObj's value is
        // pointing to String
        printObj.setPrintValue("Hello");
        // It still allows us to cast it to anything:
        int value2 = (int) printObj.getPrintValue();
        /*
         * This does not cause a compile-time issue, but it will throw a runtime
         * exception (ClassCastException) which is why we need generics—they catch this
         * at compile time
         */
    }
}