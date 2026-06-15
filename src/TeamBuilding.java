import java.util.HashSet;
import java.util.Scanner;

public class TeamBuilding {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int pair = sc.nextInt();

        int[][] pairs = new int[pair][2];

        for (int i = 0; i < pair; i++) {
            pairs[i][0] = sc.nextInt();
            pairs[i][1] = sc.nextInt();
        }


        HashSet<Integer> initial = new HashSet<>(n);
        for (int i = 1; i <= n; i++) initial.add(i);

        HashSet<Integer> teamA = new HashSet<>(n);
        HashSet<Integer> teamB = new HashSet<>(n);

        for (int init : initial) {

            for (int i = 0; i < pair; i++) {
                for (int j = 0; j < pairs[i].length; j++) {
                    if (pairs[i][j] == init) {
                        teamA.add(init);
                        teamA.add(pairs[i][1 - j]);
                    }


                }
            }

        }
    }
}