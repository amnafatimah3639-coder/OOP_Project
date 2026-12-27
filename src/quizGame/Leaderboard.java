package quizGame;
import java.util.ArrayList;
import java.util.List;

// Keeps every finished attempt and shows them best-first. */
public class Leaderboard {

    private final List<Player> entries;

    public Leaderboard(List<Player> existing) {
        this.entries = new ArrayList<>(existing);
    }

    public void add(Player p) { entries.add(p); }

    public List<Player> getEntries() { return entries; }

    public void display() {
        if (entries.isEmpty()) {
            System.out.println("No scores yet. Be the first to play!");
            return;
        }

        // Sort a COPY so the original list keeps its order.
        List<Player> sorted = new ArrayList<>(entries);

        // Bubble sort: keep comparing neighbours and swapping them
        // until the best player is at the front.
        for (int i = 0; i < sorted.size() - 1; i++) {
            for (int j = 0; j < sorted.size() - 1 - i; j++) {
                Player a = sorted.get(j);
                Player b = sorted.get(j + 1);

                boolean swap = false;
                if (a.getScore() < b.getScore()) {
                    // a has a lower score, so it should move down
                    swap = true;
                } else if (a.getScore() == b.getScore()
                        && a.getPercentage() < b.getPercentage()) {
                    // same score, but a has a lower percentage, so it moves down
                    swap = true;
                }

                if (swap) {
                    sorted.set(j, b);
                    sorted.set(j + 1, a);
                }
            }
        }

        System.out.println("\n=== LEADERBOARD ===");
        for (int i = 0; i < sorted.length; i++) {
            Player p = sorted[i];
            int percent = (int) Math.round(p.getPercentage());
            System.out.println((i + 1) + ". " + p.getName() + "  "
                    + p.getScore() + " / " + p.getMaxScore()
                    + " (" + percent + "%)");
        }
    }
}
