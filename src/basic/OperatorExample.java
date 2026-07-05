package basic;
public class OperatorExample{
    public static void main(String[] args){
        int a = 10;
        int b = 20;


        // Arithemetic operators
        int sum = a+b;
        int mul = a*b;
        int diff = b-a;
        int div = a/b;
        int mod = a%b;
        System.out.println("Sum of a and b is: " + sum);
        System.out.println("Product of a and b is: " + mul);
        System.out.println("Difference of b and a is: " + diff);
        System.out.println("Quotient of a and b is: " + div);
        System.out.println("Remainder of a and b is: " + mod);

        // Logical operators
        boolean x = true;
        boolean y = false;

        System.out.println("Logical AND of x and y is: " + (x && y));
        System.out.println("Logical OR of x and y is: " + (x || y));

        // ternary operator
        int max = (a>b)?a:b;
        System.out.println("Maximum of a and b is: " + max);

        // Bitwise operators
        int bitwiseAnd = a & b;
        int bitwiseOr = a | b;
        System.out.println("Bitwise AND of a and b is: " + bitwiseAnd);
        System.out.println("Bitwise OR of a and b is: " + bitwiseOr);


    }
}