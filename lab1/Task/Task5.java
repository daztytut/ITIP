import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {
         Scanner scan = new Scanner(System.in);
        int days = scan.nextInt();
        System.out.println(daysToWeeks(days));
     }
     public static String daysToWeeks(int days) {
        int weeks = days / 7; 
        int rememberDays = days % 7;

        String formatDay;
        String formatWeek; 
        if (weeks == 1){
            formatWeek = "неделя";
        } else if(2 <= weeks && weeks <= 4){
            formatWeek = "недели";        
        } else {
            formatWeek = "недель";  
        }

         if (rememberDays == 1){
            formatDay = "день";
        } else if(2 <= rememberDays && rememberDays <= 4){
            formatDay = "дня";        
        } else {
            formatDay = "дней";  
        }
        return weeks + " " + formatWeek + "и " + rememberDays + " " + formatDay; 
    }
}
