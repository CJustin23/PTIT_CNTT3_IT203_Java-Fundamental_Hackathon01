public class Bai02P2 {
    public static int[] insertIndex(int[] arr, int x, int index) {
        int[] newArr = new int[arr.length + 1];
        for (int i = 0; i < index; i++) {
            newArr[i] = arr[i];
        }
        newArr[index] = x;
        for (int i = index; i < arr.length; i++) {
            newArr[i + 1] = arr[i];
        }
        return newArr;
    }
    // Main
    public static void main(String[] args) {
         int[] arr = {10, 20, 30, 40};
         int x = 25;
         int index = 2;
         for (int num : insertIndex(arr, x, index)) {
             System.out.print(num + " ");
         }
     }
 }