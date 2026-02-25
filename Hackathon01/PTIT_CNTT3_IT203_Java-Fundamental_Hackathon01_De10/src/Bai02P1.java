public class Bai02P1 {
    public static int DayConTangLienTiep(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }
        int maxLength = 1;
        int currentLength = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) {
                currentLength++;
            } else {
                maxLength = Math.max(maxLength, currentLength);
                currentLength = 1;
            }
        }
        maxLength = Math.max(maxLength, currentLength);
        return maxLength;
    }
// Main
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 6, 7, 2, 5, 6};
        int result = Bai02P1.DayConTangLienTiep(arr);
        System.out.println("Độ dài dãy tăng liên tiếp dài nhất: " + result);
    }
}



