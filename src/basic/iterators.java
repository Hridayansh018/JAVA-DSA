package basic;
public class iterators {
    public static void main(String[] args){
        for(int i = 0; i<5; i++){
            System.out.println(i);
        }
        
        int count = 0;
        while (count<5){
            System.out.println(count);
            count++;
        }

        int x = 0;
        do {
            System.out.println("Do-while: " + x);
            x++;
        } while (x < 3);
    }
}
