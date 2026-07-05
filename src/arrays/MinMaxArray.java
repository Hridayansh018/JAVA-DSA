package arrays;

public class MinMaxArray {
    static int findmin(int[] arr){
        int min = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }
    
    static int findmax(int[] arr){
        int max = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
    
    public static void main(String[] args) {
        int[] arr = {32,45,75,78,32,21,43,56,97};
        System.out.println("MIN / MAX Elements of the array");
        System.out.println("=================================");
        System.out.println("Min Element of the array is " + findmin(arr));
        System.out.println("Max Element of the array is " + findmax(arr));
        System.out.println("=================================");

    }
}