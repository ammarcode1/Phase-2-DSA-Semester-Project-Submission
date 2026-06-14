import java.util.LinkedList;
import java.util.Stack;

class GameSession {
    int sessionId;
    LinkedList<Player> players;
    Stack<String> actionHistory;

    GameSession(int sessionId) {
        this.sessionId = sessionId;
        this.players = new LinkedList<>();
        this.actionHistory = new Stack<>();
    }

    void addPlayer(Player p) {
        players.add(p);
    }

    void addAction(String action) {
        actionHistory.push(action);
    }

    String undoLastAction() {
        if (actionHistory.isEmpty()) {
            return "No actions to undo.";
        }
        return actionHistory.pop();
    }

    void printSessionInfo() {
        System.out.println("Session ID: " + sessionId);
        System.out.println("Players in session:");
        for (Player p : players) {
            System.out.println("  " + p);
        }
        System.out.println("Action history (top to bottom): " + actionHistory);
    }
}

