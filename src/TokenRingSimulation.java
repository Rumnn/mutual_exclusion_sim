import java.util.*;

public class TokenRingSimulation {
    public static void main(String[] args) {
        List<String> log = new ArrayList<>();
        int n = 5;
        Set<Integer> wantsResource = new HashSet<>(Arrays.asList(2, 4, 1));
        int tokenHolder = 0;

        log.add("=== TOKEN-RING MUTUAL EXCLUSION SIMULATION ===");
        log.add("Logical ring: P0 -> P1 -> P2 -> P3 -> P4 -> P0");
        log.add("Initial token holder: P0");
        for (int step = 1; step <= 10; step++) {
            log.add("Step " + step + ": Token at P" + tokenHolder);
            if (wantsResource.contains(tokenHolder)) {
                log.add("P" + tokenHolder + ": ENTER critical section");
                log.add("P" + tokenHolder + ": uses shared resource safely");
                log.add("P" + tokenHolder + ": EXIT critical section");
                wantsResource.remove(tokenHolder);
            } else {
                log.add("P" + tokenHolder + ": does not need resource, passes token");
            }
            tokenHolder = (tokenHolder + 1) % n;
        }
        log.add("RESULT: Only the token holder can enter the critical section; starvation is avoided by ring order.");
        log.forEach(System.out::println);
    }
}
