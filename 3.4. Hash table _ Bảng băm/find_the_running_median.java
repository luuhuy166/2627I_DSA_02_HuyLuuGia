import java.io.*;
import java.util.*;

public class Solution {

    static class Node implements Comparable<Node> {
        int val;
        int id;

        Node(int val, int id) {
            this.val = val;
            this.id = id;
        }

        @Override
        public int compareTo(Node other) {
            if (this.val != other.val) {
                return Integer.compare(this.val, other.val);
            }
            return Integer.compare(this.id, other.id);
        }
    }

    public static List<Double> runningMedian(List<Integer> a) {
        List<Double> result = new ArrayList<>();
        TreeSet<Node> tree = new TreeSet<>();
        Node left = null;
        Node right = null;

        for (int i = 0; i < a.size(); i++) {
            Node node = new Node(a.get(i), i);
            int prevSize = tree.size();
            tree.add(node);

            if (prevSize == 0) {
                left = node;
                right = node;
            } else if (prevSize % 2 == 1) {
                if (node.compareTo(left) < 0) {
                    left = tree.lower(left);
                } else {
                    right = tree.higher(left);
                }
            } else {
                if (node.compareTo(left) < 0) {
                    right = left;
                } else if (node.compareTo(right) > 0) {
                    left = right;
                } else {
                    left = node;
                    right = node;
                }
            }

            result.add((left.val + right.val) / 2.0);
        }

        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line != null) {
            int n = Integer.parseInt(line.trim());
            List<Integer> a = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                a.add(Integer.parseInt(br.readLine().trim()));
            }
            List<Double> medians = runningMedian(a);
            StringBuilder sb = new StringBuilder();
            for (double m : medians) {
                sb.append(String.format(Locale.US, "%.1f\n", m));
            }
            System.out.print(sb.toString());
        }
    }
}