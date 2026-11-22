import java.util.*;

public class Pairs {

    public static int pairs(int k, int[] arr) {
        Set<Long> set = new HashSet<>();
        for (int num : arr) {
            set.add((long) num);
        }

        int count = 0;
        for (int num : arr) {
            if (set.contains((long) num + k)) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }
            System.out.println(pairs(k, arr));
        }
        scanner.close();
    }
}