import java.util.*;

public class Adjacent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] arr = {
            sc.next().split(""),
            sc.next().split("")
        };

        String d1 = arr[0][0] + arr[1][1];
        String d2 = arr[0][1] + arr[1][0];

        if (d1.equals("AD") || d1.equals("DA") || d2.equals("AD") || d2.equals("DA")) {
            System.out.println("No");
        } else {
            System.out.println("Yes");
        }
    }
}