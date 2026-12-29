import java.util.Scanner;

public class SimpleAscii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine(); 
        String s = input.toLowerCase();
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                count[c - 'a']++;
            }
        }
         long totalPairs = 0;
        for (int i = 0; i < 26; i++) {
            long k = count[i];
            if (k > 1) {
                totalPairs += (k * (k - 1)) / 2;
            }
        }

        System.out.println(totalPairs);
        sc.close();
    }
}