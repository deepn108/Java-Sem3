package col;

import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class ListUsingSet {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Set<Integer> set = new HashSet<>();

        System.out.println("How many items do you want to enter?");
        int item = in.nextInt();

        for (int i = 0; i < item; i++) {
            System.out.print("Enter item " + (i + 1) + ": ");
            int num = in.nextInt();
            if (!set.add(num)) {
                System.out.println(num + " already exists, skipping.");
                i--;
            }
        }

        int sum = 0;
        for (int num : set) {
            sum += num;
        }

        System.out.println("Set: " + set);
        System.out.println("Sum of " + set.size() + " items is: " + sum);
        in.close();
    }
}