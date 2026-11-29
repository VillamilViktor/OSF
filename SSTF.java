/**
 * SSTF.java
 * Owner: Rohan Viktor B. Villamil
 *
 * Shortest Seek Time First (SSTF) disk scheduling.
 * Rules: ties go to the lower cylinder, duplicates are served one after another.
 * Logic only. No user interface code here.
 */
public class SSTF {

    // Algorithm result
    public int startHead;
    public int[] order;
    public int[] movement;
    public int total;
    public double average;

    
    public void run(int[] requests, int head) {

        int n = requests.length;
        startHead = head;
        order = new int[n];
        movement = new int[n];
        total = 0;

        boolean[] served = new boolean[n];
        int current = head;

        for (int step = 0; step < n; step++) {

            int best = -1;
            for (int i = 0; i < n; i++) {
                if (served[i]) {
                    continue;
                }
                if (best == -1) {
                    best = i;
                } else {
                    int distI = Math.abs(requests[i] - current);
                    int distBest = Math.abs(requests[best] - current);
                    if (distI < distBest) {
                        best = i;
                    } else if (distI == distBest && requests[i] < requests[best]) {
                        best = i;   // tie: the lower cylinder goes first
                    }
                }
            }

            served[best] = true;
            order[step] = requests[best];
            movement[step] = Math.abs(requests[best] - current);
            total = total + movement[step];
            current = requests[best];
        }

        average = (double) total / n;
    }
}