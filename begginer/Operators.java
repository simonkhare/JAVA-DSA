package begginer;
public class Operators {
    public static void main(String[] args) {
        // Arithmetic Operators
        int x = 10;
        int y = 5;
        System.out.println(x + y); // Addition
        System.out.println(x - y); // Subtraction
        System.out.println(x * y); // Multiplication
        System.out.println(x / y); // Division
        System.out.println(x % y); // Modulus

        System.out.println("END OF ARITHMETIC OPERATORS");

        //Relational Operators
        System.out.println(x > y);  // Greater than
        System.out.println(x < y);  // Less than
        System.out.println(x >= y); // Greater than or equal to
        System.out.println(x <= y); // Less than or equal to
        System.out.println(x == y); // Equal to
        System.out.println(x != y); // Not equal to

        System.out.println("END OF RELATIONAL OPERATORS");    

        // Logical Operators
        boolean a = true;
        boolean b = false;
        System.out.println(a && b); // Logical AND
        System.out.println(a || b); // Logical OR
        System.out.println(!a);     // Logical NOT

        System.out.println("END OF LOGICAL OPERATORS");

        //Unary Operators
        int z = 5;
        System.out.println(z++); // Post-increment
        System.out.println(++z); // Pre-increment   
        System.out.println(z--); // Post-decrement
        System.out.println(--z); // Pre-decrement   

        System.out.println("END OF UNARY OPERATORS");

        // Assignment Operators
        int m = 10;
        m += 5; // Addition assignment  
        m -= 3; // Subtraction assignment
        m *= 2; // Multiplication assignment
        m /= 4; // Division assignment
        m %= 3; // Modulus assignment

        System.out.println("END OF ASSIGNMENT OPERATORS");

        // Bitwise Operators
        int p = 5;  // Binary: 0101
        int q = 3;  // Binary: 0011
        System.out.println(p & q); // Bitwise AND
        System.out.println(p | q); // Bitwise OR
        System.out.println(p ^ q); // Bitwise XOR
        System.out.println(~p);    // Bitwise NOT
        System.out.println(p << 1); // Left shift
        System.out.println(p >> 1); // Right shift

        System.out.println("END OF BITWISE OPERATORS");

        // Ternary Operator
        int age = 18;   
        String result = (age >= 18) ? "Eligible to vote" : "Not eligible to vote";
        System.out.println(result);

        System.out.println("END OF TERNARY OPERATOR");

        // instanceof Operator
        String str = "Hello";
        System.out.println(str instanceof String);
        System.out.println("END OF INSTANCEOF OPERATOR");
    }
}
