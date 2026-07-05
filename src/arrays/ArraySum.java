package arrays;

public class ArraySum {
    public static void main(String[] args){
        int[] nums = {1,2,3,4,5,6,7,8,9};
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum = sum + nums[i];
        }
        System.out.println("Sum of arrays is : " + sum);
    }
}
