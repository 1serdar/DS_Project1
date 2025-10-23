
public class KorekogluYamanNode {

    String type;            // kutunun turu: "Treasure", "Trap", "Empty", vb.
    int points;
    int move;
    KorekogluYamanNode next;              // baglı listedekiş bir sonraki node'u isaret eder

    public KorekogluYamanNode(String type, int points, int move) {
        // yeni node olusturur. type, point ve move bilgisi alır.
        this.type = type;
        this.points = points;
        this.move = move;
        this.next = null;
    }
}
