import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class MeetingJava {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        ArrayList<Meeting> meetings = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] request = br.readLine().split(" ");
            if (request[0].equals("APPOINT")) {

                int day = Integer.parseInt(request[1]);
                String[] timeAsStr = request[2].split(":");
                int timeInMin = Integer.parseInt(timeAsStr[0]) * 60 + Integer.parseInt(timeAsStr[1]);
                int duration = Integer.parseInt(request[3]);
                int k = Integer.parseInt(request[4]);
                String[] names = Arrays.copyOfRange(request, 5, request.length);
                Meeting newMeeting = new Meeting(day, timeInMin, duration, k, names);
                String failsNames = check(meetings, newMeeting);
                if (failsNames.isEmpty()) {
                    meetings.add(newMeeting);
                    meetings.sort(
                            Comparator.comparingInt((Meeting m) -> m.day)
                                    .thenComparingInt((Meeting m) -> m.time)
                    );
                    System.out.println("OK");
                } else  {
                    System.out.println("FAIL");
                    System.out.println(failsNames);
                }

            } else {
                for (Meeting meeting : meetings) {
                    int day = Integer.parseInt(request[1]);
                    String name = request[2];
                    if ((meeting.day == day) && (Arrays.asList(meeting.names).contains(name))) {
                        System.out.println(meeting.toString());
                    }
                }

            }

        }
        br.close();
    }

    static String check(ArrayList<Meeting> meetings, Meeting newMeeting) {
        StringBuilder failsNames = new StringBuilder();
        for (String name : newMeeting.names) {
            for (Meeting meeting : meetings) {
                if ((Arrays.asList(meeting.names).contains(name))) {
                    if ((newMeeting.time + newMeeting.duration > meeting.time) || (meeting.time + meeting.duration < newMeeting.time)) {
                        if (failsNames.indexOf(name) == -1) {
                            failsNames.append(name).append(" ");
                        }
                    }
                }
            }
        }
        return failsNames.toString();
    }
}
