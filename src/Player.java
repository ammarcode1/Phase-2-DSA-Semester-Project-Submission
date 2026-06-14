class Player implements Comparable<Player> {
    int id;
    String name;
    int score;

    Player(int id, String name, int score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public int compareTo(Player other) {
        return this.score - other.score;
    }

    public String toString() {
        return "Name: " + name + ", ID: " + id + ", Score: " + score;
    }
}


