import java.util.Scanner;

public class Library {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        while (input.hasNextLong()) {
            long limit = input.nextLong();
            long reserve = input.nextLong();
            byte day = input.nextByte();

            int daysWithReading = 0;
            int needToRead = 1;

            while (true) {
                if (day > 5) {
                    if (needToRead <= reserve) {
                        reserve -= needToRead;
                    } else break;
                } else {
                    if (reserve + limit >= needToRead) {
                        reserve = reserve + limit - needToRead;
                    } else break;
                }
                daysWithReading++;
                needToRead++;
                day++;
                if (day == 8) day = 1;
            }
            System.out.println(daysWithReading);
        }
    }
}
