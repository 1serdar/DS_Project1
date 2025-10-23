
import java.util.Random;

public class KorekogluYamanLinkedlist {

    KorekogluYamanNode head;
    Random random = new Random();

    public void generateBoard(int size, boolean isLevel2) {
        // size boyutunda rastgele nodelar oluşturup oyun tahtasını kurar
        for (int i = 0; i < size; i++) {
            String type;
            int points;
            int move = 0;

            int rand = random.nextInt(isLevel2 ? 5 : 3); // random sayı üretir hangisi çıakrsa node'a o özelliği ekler
            if (rand == 0) {
                type = "Treasure";
                points = 10;
            } else if (rand == 1) {
                type = "Trap";
                points = -5;
            } else if (rand == 2) {
                type = "Empty";
                points = 0;
            } else if (rand == 3) {
                type = "Move Forward";
                points = 0;
                move = 2;
            } else {
                type = "Move Backward";
                points = 0;
                move = -2;
            }

            addNode(type, points, move);  // yeni nodu u tahtaya ekler
        }
    }

    public void addNode(String type, int points, int move) {
        // verilen özelliklere sahip yeni node u oluşturup tahtaya ekler
        KorekogluYamanNode newNode = new KorekogluYamanNode(type, points, move);
        if (head == null) {
            head = newNode; // listeyi kontrol eder eğer boş ise başa ekler
        } else {
            KorekogluYamanNode temp = head;
            while (temp.next != null) {
                temp = temp.next; // listenin sonuna kadar gider yeni node'u son node'dan sonrasına ekler 
            }
            temp.next = newNode;
        }
    }

    public void printBoard() {
        KorekogluYamanNode temp = head;
        int index = 1;
        System.out.println("----- Level 1 Board Map -----");
        while (temp != null) {
            System.out.println("[" + index + "] " + temp.type + " (Points: " + temp.points + ")");
            temp = temp.next;
            index++;
        }
        System.out.println("-----------------------------");
    }
}
