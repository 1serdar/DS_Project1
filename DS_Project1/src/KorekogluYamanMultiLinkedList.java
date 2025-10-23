
import java.util.Random;

public class KorekogluYamanMultiLinkedList {

    KorekogluYamanMultiNode head;
    KorekogluYamanMultiNode[] nodes; // tüm kutuları tutmak için bir dizii
    Random random = new Random();

    public void generateBoard(int size) {
        nodes = new KorekogluYamanMultiNode[size]; // boyuta göre kutu dizisi oluşturur

        for (int i = 0; i < size; i++) {
            String type;
            int points = 0;
            int targetIndex = -1;

            int rand = random.nextInt(3);

            if (rand == 0) {
                type = "Treasure";
                points = 10;
            } else if (rand == 1) {
                type = "Trap";
                points = -5;
            } else {
                type = "Empty";
            }

            nodes[i] = new KorekogluYamanMultiNode(type, points, -1); // yeni kutu oluşturup diziye ekler
        }

        nodes[2] = new KorekogluYamanMultiNode("Move Forward", 0, 24);  // yeri ssabit move kutuları oluşturur. 
        nodes[10] = new KorekogluYamanMultiNode("Move Forward", 0, 19);
        nodes[16] = new KorekogluYamanMultiNode("Move Backward", 0, 4);
        nodes[26] = new KorekogluYamanMultiNode("Move Backward", 0, 0);

        for (int i = 0; i < size - 1; i++) { //her kutuyu bir sonrakine bağlamak için kod satırı
            nodes[i].next = nodes[i + 1];
        }

        for (int i = 0; i < size; i++) {
            if (nodes[i].targetIndex != -1) {
                nodes[i].goToNode = nodes[nodes[i].targetIndex];
            }
        }

        head = nodes[0];
    }

    public void printBoard() {
        // oyun tahtasını yazdırır
        System.out.println("----- Level 2 Board Map -----");
        for (int i = 0; i < nodes.length; i++) {
            KorekogluYamanMultiNode node = nodes[i];
            System.out.print("[" + (i + 1) + "] " + node.type);

            if (node.type.equals("Move Forward") || node.type.equals("Move Backward")) {
                if (node.targetIndex != -1) {
                    System.out.print(" (Jump to: " + (node.targetIndex + 1) + ")");
                }
            } else {
                System.out.print(" (Points: " + node.points + ")");
            }

            System.out.println();
        }
        System.out.println("-----------------------------");
    }

}
