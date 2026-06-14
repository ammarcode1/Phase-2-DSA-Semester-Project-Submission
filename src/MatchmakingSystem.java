import java.util.HashMap;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

class MatchmakingSystem {
    HashMap<Integer, Player> playerRegistry;
    Queue<Player> waitingPool;
    PriorityQueue<Player> matchQueue;

    MatchmakingSystem() {
        playerRegistry = new HashMap<>();
        waitingPool = new LinkedList<>();
        matchQueue = new PriorityQueue<>();
    }

    void registerPlayer(Player p) {
        playerRegistry.put(p.id, p);
        waitingPool.add(p);
        System.out.println(p.name + " added to waiting pool.");
    }

    void moveToMatchQueue() {
        while (!waitingPool.isEmpty()) {
            matchQueue.add(waitingPool.poll());
        }
        System.out.println("All waiting players moved to matchmaking queue.");
    }

    GameSession tryMatch(int sessionId) {
        if (matchQueue.size() < 2) {
            System.out.println("Not enough players to start a match.");
            return null;
        }

        GameSession session = new GameSession(sessionId);
        Player p1 = matchQueue.poll();
        Player p2 = matchQueue.poll();
        session.addPlayer(p1);
        session.addPlayer(p2);

        System.out.println("Match created: " + p1.name + " vs " + p2.name);
        return session;
    }

    Player getPlayer(int id) {
        return playerRegistry.get(id);
    }
}

