import java.util.*;

public class DecentralizedVotingSimulation {
    static class Coordinator {
        int id;
        Integer grantedTo = null;
        Coordinator(int id) { this.id = id; }
        boolean requestVote(int pid) {
            if (grantedTo == null) {
                grantedTo = pid;
                return true;
            }
            return false;
        }
        void releaseVote(int pid) {
            if (Objects.equals(grantedTo, pid)) grantedTo = null;
        }
    }

    public static void main(String[] args) {
        List<String> log = new ArrayList<>();
        int n = 5;
        int majority = n / 2 + 1;
        Coordinator[] coordinators = new Coordinator[n];
        for (int i = 0; i < n; i++) coordinators[i] = new Coordinator(i);

        log.add("=== DECENTRALIZED VOTING MUTUAL EXCLUSION SIMULATION ===");
        log.add("Replicas/coordinators: C0..C4, majority needed = " + majority);

        int p1Votes = 0;
        log.add("P1 requests votes from all coordinators");
        for (Coordinator c : coordinators) {
            boolean ok = c.requestVote(1);
            log.add("C" + c.id + " -> P1: " + (ok ? "VOTE" : "DENY"));
            if (ok) p1Votes++;
            if (p1Votes == majority) break;
        }
        log.add("P1 collected votes = " + p1Votes + ", ENTER critical section");

        int p2Votes = 0;
        log.add("P2 requests votes while P1 is using the resource");
        for (Coordinator c : coordinators) {
            boolean ok = c.requestVote(2);
            log.add("C" + c.id + " -> P2: " + (ok ? "VOTE" : "DENY"));
            if (ok) p2Votes++;
        }
        log.add("P2 collected votes = " + p2Votes + " < " + majority + ", so P2 backs off and waits");

        log.add("P1 exits and releases its votes");
        for (Coordinator c : coordinators) c.releaseVote(1);

        p2Votes = 0;
        log.add("P2 retries after backoff");
        for (Coordinator c : coordinators) {
            boolean ok = c.requestVote(2);
            log.add("C" + c.id + " -> P2: " + (ok ? "VOTE" : "DENY"));
            if (ok) p2Votes++;
            if (p2Votes == majority) break;
        }
        log.add("P2 collected votes = " + p2Votes + ", ENTER critical section");
        log.add("RESULT: A process can enter only after receiving a majority of votes.");
        log.forEach(System.out::println);
    }
}
