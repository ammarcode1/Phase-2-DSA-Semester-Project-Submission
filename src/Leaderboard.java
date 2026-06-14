import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

class Leaderboard {
    HashMap<Integer, Integer> playerScores;
    MatchmakingSystem matchmaking;

    Leaderboard(MatchmakingSystem matchmaking) {
        playerScores = new HashMap<>();
        this.matchmaking = matchmaking;
    }

    void updateScore(int playerId, int points) {
        int current = playerScores.getOrDefault(playerId, 0);
        playerScores.put(playerId, current + points);
    }

    void displayLeaderboard() {
        if (playerScores.isEmpty()) {
            System.out.println("Leaderboard is empty.");
            return;
        }

        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(playerScores.entrySet());
        entries.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("---- Leaderboard ----");
        int rank = 1;
        for (Map.Entry<Integer, Integer> entry : entries) {
            Player p = matchmaking.getPlayer(entry.getKey());
            String name = (p != null) ? p.name : "Unknown";
            System.out.println(rank + ". " + name + " - Score: " + entry.getValue());
            rank++;
        }
    }
}
