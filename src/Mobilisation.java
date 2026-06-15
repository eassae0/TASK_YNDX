import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;

public class Mobilisation {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] dev = Arrays.stream(br.readLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();
        int[] man = Arrays.stream(br.readLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int n = dev.length;

        int countOfCertificate = Integer.parseInt(br.readLine());

        Integer[] indices = new Integer[dev.length];
        for (int i = 0; i < indices.length; i++) indices[i] = i;

        Arrays.sort(indices, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                int diff1 = dev[o1] - man[o1];
                int diff2 = dev[o2] - man[o2];
                return Integer.compare(diff2, diff1);
            }
        });

        int benefit = 0;

        for (int i = 0; i < n; i++) {
            int idx = indices[i];

            if (i < dev.length / 2) {
                benefit += dev[idx];
            } else {
                benefit += man[idx];
            }
        }

        for (int i = 0; i < countOfCertificate; i++) {

            String[] certificate = br.readLine().split(" ");

            int targetPerson = Integer.parseInt(certificate[0]);
            int typeTargetPerson = Integer.parseInt(certificate[1]);

            for (int j = 0; j < indices.length; j++) {
                if (indices[j] == targetPerson) {


                    if (j < dev.length / 2 && typeTargetPerson == 1) {
                        benefit += Integer.parseInt(certificate[2]);
                    } else if (j < dev.length / 2 && typeTargetPerson == 2) {

                    }
                }
            }

        }


    }
}
