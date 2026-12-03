import java.util.*;

public class TuneLoop {
    static class Node {
        String song;
        Node next;
        Node(String s) { song = s; }
    }

    public static void main(String[] args) {
        Node a = new Node("Perfect");
        Node b = new Node("Believer");
        Node c = new Node("Shape of You");
        a.next = b;  b.next = c;  c.next = a;      // last song points back to first

        Map<String, Integer> plays = new HashMap<>();  // counts plays per song
        Node cur = a;
        for (int i = 0; i < 5; i++) {              // play 5 times, more than 3 songs
            System.out.println("Playing: " + cur.song);
            plays.merge(cur.song, 1, Integer::sum);
            cur = cur.next;                        // move to next song
        }
        System.out.println(plays);
    }
}