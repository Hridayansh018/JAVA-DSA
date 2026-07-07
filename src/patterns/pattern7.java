package patterns;

public class pattern7 {
    public static void main(String[] args){
        int n = 5;
        // upper half
        for(int i = 0; i< n; i++){
            // Star
            for(int j = 1; j<= n-i; j++){
                System.out.print("*");
            }
            // space
            for(int k = 0; k <= i*2; k++ ){
                System.out.print(" ");
            }
            // Star
            for(int s = 1; s<= n-i; s++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        // lower half
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++ ){
                System.out.print("*");
            }
            for(int k = 0; k<= 2*(n-i); k++){
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++ ){
                System.out.print("*");
            }
            System.out.println();
        }
        
    }
}
