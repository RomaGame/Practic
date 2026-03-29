import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import static java.lang.Integer.parseInt;


public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество чисел:");
        int n = scanner.nextInt();
        ArrayList<Integer> nums = new ArrayList<>();
        for (int i = 0; i<n; i++){
            System.out.println("Введите число номер " + (i+1) + ": ");
            int k = scanner.nextInt();
            nums.add(k);
        }
        System.out.println("Минимальное число: " + MinVal(nums));
    }

    public static int MinVal(ArrayList<Integer> list){
        int min = 0;
        for (int i = 0; i < list.size(); i++) {
            min = Math.min(min, list.get(i));
        }
        return min;
    }

}