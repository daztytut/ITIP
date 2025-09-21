import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String a = scan.nextLine();
        System.out.println(isPalindrome(a));
    }
    public static String reverseString(String s) {
        String reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
        return reversed;
    }
    public static boolean isPalindrome(String s) {
        String rev = reverseString(s);
        return s.equals(rev);
    }
}