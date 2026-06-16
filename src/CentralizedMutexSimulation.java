import java.util.*;

public class CentralizedMutexSimulation {
    static class Coordinator {
        private Integer current = null;
        private final Queue<Integer> queue = new LinkedList<>();
        private final List<String> log;

        Coordinator(List<String> log) { this.log = log; }

        void request(int pid) {
            log.add("P" + pid + " -> Coordinator: REQUEST");
            if (current == null) {
                current = pid;
                log.add("Coordinator -> P" + pid + ": GRANT");
            } else {
                queue.add(pid);
                log.add("Coordinator: P" + pid + " is queued because P" + current + " is using resource");
            }
        }

        void release(int pid) {
            if (Objects.equals(current, pid)) {
                log.add("P" + pid + " -> Coordinator: RELEASE");
                current = null;
                if (!queue.isEmpty()) {
                    int next = queue.poll();
                    current = next;
                    log.add("Coordinator -> P" + next + ": GRANT from waiting queue");
                }
            }
        }

        boolean canEnter(int pid) { return Objects.equals(current, pid); }
    }

    public static void main(String[] args) {
        List<String> log = new ArrayList<>();
        Coordinator coordinator = new Coordinator(log);
        int[] requestOrder = {1, 2, 3};

        log.add("=== CENTRALIZED MUTUAL EXCLUSION SIMULATION ===");
        for (int pid : requestOrder) coordinator.request(pid);

        for (int pid : requestOrder) {
            if (coordinator.canEnter(pid)) {
                log.add("P" + pid + ": ENTER critical section");
                log.add("P" + pid + ": uses shared resource safely");
                log.add("P" + pid + ": EXIT critical section");
                coordinator.release(pid);
            }
            // after release, next process may have been granted
            for (int other : requestOrder) {
                if (other != pid && coordinator.canEnter(other)) {
                    log.add("P" + other + ": ENTER critical section");
                    log.add("P" + other + ": uses shared resource safely");
                    log.add("P" + other + ": EXIT critical section");
                    coordinator.release(other);
                }
            }
        }

        log.add("RESULT: At any moment, only the process granted by Coordinator enters the critical section.");
        log.forEach(System.out::println);
    }
}
