
public class KorekogluYamanPlayer {

    String username;
    int score;

    public KorekogluYamanPlayer(String username) {
        // yeni oyuncu olusturur. baslangic skoru sıfır
        this.username = username;
        this.score = 0;
    }

    public void addScore(int points) {
        // skora belirtilen puanı ekler
        this.score += points;
    }

    public String getUsername() {
        return username;
    }

    public int getScore() {
        return score;
    }
}
