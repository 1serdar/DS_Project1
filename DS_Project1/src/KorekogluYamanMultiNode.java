
public class KorekogluYamanMultiNode {

    String type;
    int points;
    int targetIndex;
    KorekogluYamanMultiNode next;
    KorekogluYamanMultiNode goToNode; // Eğer bu bir move kutusuysa, zıplanacak kutuya doğrudan bağlantı kurar
    boolean visited = false;

    public KorekogluYamanMultiNode(String type, int points, int targetIndex) {
        // Yeni bir kutu (KorekogluYamanMultiNode) oluşturur.
        this.type = type;
        this.points = points;
        this.targetIndex = targetIndex;
        this.goToNode = null;
    }
}
