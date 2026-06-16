import java.util.*;

public class RicartAgrawalaSimulation {
    static class Request implements Comparable<Request> {
        int timestamp;
        int pid;
        Request(int timestamp, int pid) { this.timestamp = timestamp; this.pid = pid; }
        public int compareTo(Request other) {
            if (this.timestamp != other.timestamp) return Integer.compare(this.timestamp, other.timestamp);
            return Integer.compare(this.pid, other.pid);
        }
        public String toString() { return "P" + pid + "(t=" + timestamp + ")"; }
    }

    public static void main(String[] args) {
        List<String> log = new ArrayList<>();
        int n = 3;
        Request p0 = new Request(8, 0);
        Request p2 = new Request(12, 2);
        List<Request> requests = new ArrayList<>(Arrays.asList(p0, p2));
        Collections.sort(requests);

        log.add("=== RICART-AGRAWALA DISTRIBUTED MUTEX SIMULATION ===");
        log.add("Processes: P0, P1, P2");
        log.add("P0 broadcasts REQUEST(resource, pid=0, timestamp=8)");
        log.add("P2 broadcasts REQUEST(resource, pid=2, timestamp=12)");
        log.add("P1 is idle, so P1 sends OK to P0 and P2");
        log.add("P0 and P2 compare timestamps: lower timestamp has higher priority");

        Request winner = requests.get(0);
        Request loser = requests.get(1);
        log.add("Priority order: " + requests);
        log.add("P" + loser.pid + " -> P" + winner.pid + ": OK, because P" + winner.pid + " has smaller timestamp");
        log.add("P" + winner.pid + " queues request from P" + loser.pid + " until it exits");
        log.add("P" + winner.pid + ": received " + (n - 1) + " OK messages, ENTER critical section");
        log.add("P" + winner.pid + ": uses shared resource safely");
        log.add("P" + winner.pid + ": EXIT critical section");
        log.add("P" + winner.pid + " -> P" + loser.pid + ": delayed OK");
        log.add("P" + loser.pid + ": now received all OK messages, ENTER critical section");
        log.add("P" + loser.pid + ": uses shared resource safely");
        log.add("P" + loser.pid + ": EXIT critical section");
        log.add("RESULT: Mutual exclusion is guaranteed by total ordering of Lamport timestamps.");
        log.forEach(System.out::println);
    }
}
