public class Bai01P1 {
     public static void main(String[] args) {
         String input = "JaVa  ba3k3nd   4or Stdmt iotc";
         String[] words = input.split("\\s+");
         int validWordCount = 0;
         StringBuilder validWords = new StringBuilder();
         for (String word : words) {
             if (word.matches("[a-zA-Z]+")) {
                 validWordCount++;
                 String normalWord = word.substring(0, 1).toUpperCase() +
                         word.substring(1).toLowerCase();
                 validWords.append(normalWord).append(" ");
             }
         }
         System.out.println("Số từ hợp lệ: " + validWordCount);
     }
    }