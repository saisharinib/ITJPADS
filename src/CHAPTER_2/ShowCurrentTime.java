package CHAPTER_2;
// listing 2.7
public class ShowCurrentTime {
    public static void main(String[] args) {
        long totalmilliseconds = System.currentTimeMillis();
        long totalseconds= totalmilliseconds/1000;
        long currentsecond=totalseconds%60;
        long totalminutes=totalseconds/60;
        long currentminutes= totalminutes%60;
        long totalhours = totalminutes/60;
        long currenthour=totalhours%24;
        System.out.println("Current time is " + currenthour + ":" + currentminutes + ":" + currentsecond+ "gmt");
    }
}
