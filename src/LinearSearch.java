public class LinearSearch {


    public static int linearSearch(int[] arr, int target) {
        for (int index = 0; index < arr.length; index++) {
            int element = arr[index];
            if (element == target) {
                return index;
            }

        }
        // so if thee element is not found
        return -1;
    }




    // to check for boolean
    public static boolean linearSearch2(int[] arr, int target) {
        for (int element : arr) {
            if (element == target) {
                return true;
            }

        }
        // so if thee element is not found
        return false;
    }




    public static void main(String[] args) {

        int[]nums = {10,32,3,55,20,90,87};
        int target = 5;

        int result = linearSearch(nums,target);
        if (result != -1){
            System.out.println("Element found at index " +result);

        }
        else {
            System.out.println("Element not found at array");
        }

        boolean result2 =  linearSearch2(nums,20);

        if (result2 == true){
            System.out.println("ELement found /method 2 result ");
        }

        else {
            System.out.println("element not found method 2 result");
        }

    }
}
