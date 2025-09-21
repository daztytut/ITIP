import java.util.Scanner;
public class Task3 {
     public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        System.out.println(digitSum(number));
     }
     public static int digitSum(int number) {
        int sum = 0; 
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
     }
}
