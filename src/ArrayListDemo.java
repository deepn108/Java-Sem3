package col;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        System.out.println("How many items do you want to enter?");
        int item = in.nextInt();

        for (int i = 0; i < item; i++) {
            System.out.print("Enter item " + (i + 1) + ": ");
            list.add(in.nextInt());
        }

        int sum = 0;
        for (int num : list) {
            sum += num;
        }

        System.out.println("Sum of " + list.size() + " items is: " + sum);
        in.close();
    }
}