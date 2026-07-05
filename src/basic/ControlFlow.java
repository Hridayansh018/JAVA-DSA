package basic;
public class ControlFlow {
    public static void main(String[] args) {
        // if-else statement
        int num = 10;
        if(num >0){
            System.out.println(num + " is a positive number.");
        } else if(num < 0){
            System.out.println(num + " is a negative number.");
        } else {
            System.out.println(num + " is zero.");
        }

        // switch statement
        int day = 3;
        switch(day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Invalid day");
        }
    }
}
