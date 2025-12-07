public class Topic_Variable {
    public static void main(String[] args) {
        System.out.println("This is Lecture 1_Topic Variables");
        //Primitive Data Types

        //Integertypes
        byte b = 100;
        short s = 30000;
        int i = 1_000_000;
        long l = 123456789L;

        //Floating-pointtypes
        float f = 3.14f;
        double d = 3.141592653589793;

        //Charactertype
        char c = 'A';
        char unicodeChar = '\u09AC';//exampleunicodechar

        //Boolean
        boolean isJavaFun = true;
        boolean isCold = false;

        //Print
        System.out.println("Data Type     Size(bits)  Size(Bytes)       Range                            Default Value   Example");
        System.out.println("-------------------------------------------------------------------------------------------------------------");

        System.out.println("byte       " + "   8    " + "     1     " + "    -128 to 127                " + "     0       " + "   " + b);
        System.out.println("short      " + "   16   " + "     2     " + "    -32,768 to 32,767          " + "     0       " + "   " + s);
        System.out.println("int        " + "   32   " + "     4     " + "    -2^31 to 2^31-1            " + "     0       " + "   " + i);
        System.out.println("long       " + "   64   " + "     8     " + "    -2^63 to 2^63-1            " + "     0       " + "   " + l);
        System.out.println("float      " + "   32   " + "     4     " + "    ≈ ±3.40282347E+38 (approx)  " + "     0.0f    " + "   " + f);
        System.out.println("double     " + "   64   " + "     8     " + "    ≈ ±1.7976931348623157E+308 " + "     0.0d    " + "   " + d);
        System.out.println("char       " + "   16   " + "     2     " + "    0 to 65,535 (Unicode)      " + "   '\\u0000' " + "   " + c);
        System.out.println("boolean    " + "   1    " + " (depends) " + "    true/false                 " + "    false    " + "   " + isJavaFun);

    }
}
