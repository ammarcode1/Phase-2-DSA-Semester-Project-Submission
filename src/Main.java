import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MatchmakingSystem matchmaking = new MatchmakingSystem();
        SessionManager sessionManager = new SessionManager();
        Leaderboard leaderboard = new Leaderboard(matchmaking);

        int sessionCounter = 1;
        int playerCounter = 1;

        while (true) {
            System.out.println("\n===== GAME SERVER MENU =====");
            System.out.println("1. Register Player");
            System.out.println("2. Move Players to Match Queue");
            System.out.println("3. Try Match (Create Session)");
            System.out.println("4. View Active Sessions");
            System.out.println("5. Add Action to Session");
            System.out.println("6. Undo Last Action in Session");
            System.out.println("7. End Session & Update Leaderboard");
            System.out.println("8. View Leaderboard");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter player name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Score: ");
                    int elo = sc.nextInt();
                    Player p = new Player(playerCounter, name, elo);
                    matchmaking.registerPlayer(p);
                    playerCounter++;
                    break;

                case 2:
                    matchmaking.moveToMatchQueue();
                    break;

                case 3:
                    GameSession session = matchmaking.tryMatch(sessionCounter);
                    if (session != null) {
                        sessionManager.createSession(session);
                        sessionCounter++;
                    }
                    break;

                case 4:
                    sessionManager.listSessions();
                    break;

                case 5:
                    System.out.print("Enter session ID: ");
                    int sid1 = sc.nextInt();
                    GameSession s1 = sessionManager.getSession(sid1);
                    if (s1 == null) {
                        System.out.println("Session not found.");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter action description: ");
                    String action = sc.nextLine();
                    s1.addAction(action);
                    System.out.println("Action added.");
                    break;

                case 6:
                    System.out.print("Enter session ID: ");
                    int sid2 = sc.nextInt();
                    GameSession s2 = sessionManager.getSession(sid2);
                    if (s2 == null) {
                        System.out.println("Session not found.");
                        break;
                    }
                    System.out.println("Undone action: " + s2.undoLastAction());
                    break;

                case 7:
                    System.out.print("Enter session ID to end: ");
                    int sid3 = sc.nextInt();
                    GameSession s3 = sessionManager.getSession(sid3);
                    if (s3 == null) {
                        System.out.println("Session not found.");
                        break;
                    }
                    System.out.print("Enter winner's player ID: ");
                    int winnerId = sc.nextInt();

                    for (Player player : s3.players) {
                        if (player.id == winnerId) {
                            leaderboard.updateScore(player.id, 10);
                        } else {
                            leaderboard.updateScore(player.id, 0);
                        }
                    }
                    sessionManager.endSession(sid3);
                    break;

                case 8:
                    leaderboard.displayLeaderboard();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }
}

