import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int celsius = scan.nextInt();
        int fahrenheit = toFahrenheit(celsius);
        System.out.println(fahrenheit);
    }

    public static int toFahrenheit(int celsius) {
        return celsius * 9 / 5 + 32;
    }  
}
