import java.util.HashMap;

class SessionManager {
    HashMap<Integer, GameSession> activeSessions;

    SessionManager() {
        activeSessions = new HashMap<>();
    }

    void createSession(GameSession s) {
        activeSessions.put(s.sessionId, s);
        System.out.println("Session " + s.sessionId + " created.");
    }

    GameSession getSession(int sessionId) {
        return activeSessions.get(sessionId);
    }

    void endSession(int sessionId) {
        if (activeSessions.remove(sessionId) != null) {
            System.out.println("Session " + sessionId + " ended.");
        } else {
            System.out.println("Session not found.");
        }
    }

    void listSessions() {
        if (activeSessions.isEmpty()) {
            System.out.println("No active sessions.");
            return;
        }
        for (GameSession s : activeSessions.values()) {
            s.printSessionInfo();
        }
    }
}

