package begginer;
public class DataTypes {
    public static void main(String[] args) {
        int myNum = 5;               // Integer (whole number)
        float myFloatNum = 5.99f;   // Floating point number
        char myLetter = 'D';         // Character
        boolean myBool = true;       // Boolean
        String myText = "Hello";     // String
   
// type castimg 
/*

Implicit Casting (automatically) - converting a smaller type to a larger type size

 byte --> short --> char --> int --> long --> float --> double

 */
        byte num1 = 9;
        int num2 = num1; // Automatic casting: byte to int

 /*
 Explicit Casting (manually) - converting a larger type to a smaller size type
this type casteing can lead to data loss
 double --> float --> long --> int --> char --> short --> byte

 */
        int myInt = 9;
       short myShort = (short) myInt; // Manual casting: int to short
 }
}