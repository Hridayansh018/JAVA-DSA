package arrays;

public class ArrayBasics {
    public static void main(String[] args){
        //Declaration
        int[] arr1 = new int[5];
        //Initialization
        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;
        arr1[3] = 40;
        arr1[4] = 50;
        //Accessing elements
        for(int i = 0; i < arr1.length; i++){
            System.out.println(arr1[i]);
        }

        //Declaration and Initialization
        int[] arr2 = {1,2,3,4,5};

        for (int i = 0; i <arr2.length; i++){
            System.out.println(arr2[i]);
        }

        //Alternative way to declare and initialize an array
        int[] arr3 = new int[]{5,6,7,8,9,0};
        for (int i = 0; i < arr3.length; i++){
            System.out.println(arr3[i]);
        }

        arr1[1] = 25;
        System.out.println(arr1[1]);

        for (int num : arr2) {
            System.out.print(num + " ");
        }
    }
}
