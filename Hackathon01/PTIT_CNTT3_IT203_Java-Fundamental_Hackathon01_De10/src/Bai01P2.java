public class Bai01P2 {
    public static void main(String[] args) {
        String input = "JaVa  ba3k3nd   4or Stdmt iotc";
        String[] words = input.split("\\s+");
        StringBuilder validWords = new StringBuilder();
        for (String word : words) {
            if (word.matches("[a-zA-Z]+")) {
                String normalWord = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
                validWords.append(normalWord).append(" ");
            }
        }
        System.out.println(validWords.toString().trim());
    }
}
