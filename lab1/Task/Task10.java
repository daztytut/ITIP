import java.util.Scanner;
public class Task10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int month = scan.nextInt();
        System.out.println(season(month));
    }

    public static String season(int month) {
        if (month == 12 || month == 1 || month == 2) {
            return "зима";
        } else if (month >= 3 && month <= 5) {
            return "весна";
        } else if (month >= 6 && month <= 8) {
            return "лето";
        } 

        return "осень";
    }
}