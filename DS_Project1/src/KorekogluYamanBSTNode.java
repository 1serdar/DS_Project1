
public class KorekogluYamanBSTNode {

    int score;
    String username;
    String level;
    KorekogluYamanBSTNode left;
    KorekogluYamanBSTNode right;

    public KorekogluYamanBSTNode(int score, String username, String level) {
        // yeni bir node oluşturup değerleri atıyor
        this.score = score;
        this.username = username;
        this.level = level;
        left = right = null;
    }
}
