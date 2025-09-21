import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        float length = scan.nextFloat();
        float width = scan.nextFloat(); 
        float area = area(length, width); 
        System.out.println(area);
    }
    public static float area(float length, float width){
        return length * width;
    }
}
