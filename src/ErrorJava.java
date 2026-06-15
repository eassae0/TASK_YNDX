import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class ErrorJava {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] multiply = new int[n];
        for (int i = 0; i < n; i++) {
            String[] s = br.readLine().split(" ");
            int a = Integer.parseInt(s[0]);
            int b = Integer.parseInt(s[1]);
            multiply[i] = a * b;
        }
        double total = (double) Arrays.stream(multiply).sum();
        for (int i = 0; i < n; i++) {
            System.out.println(multiply[i]/total);
        }
    }
}
