public class Meeting {
    int day;
    int time;
    int duration;
    int k;
    String[] names;

    public Meeting(int day, int time, int duration, int k, String[] names) {
        this.day = day;
        this.time = time;
        this.duration = duration;
        this.k = k;
        this.names = names;
    }

    @Override
    public String toString() {
        String timeAsStr = String.format("%02d:%02d", time/60, time%60);
        return timeAsStr + " " + duration + " " + String.join(" ", names);
    }
}
