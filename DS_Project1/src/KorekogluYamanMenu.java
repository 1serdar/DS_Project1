
import java.util.Scanner;
import java.util.Random;
import java.io.*;

public class KorekogluYamanMenu {

    Scanner scanner = new Scanner(System.in);

    public void start() { // start() metodu ana menüyü başlatır, kullanıcıdan seçim alır ve ilgili operasyonu başlatır
        while (true) {
            System.out.println("Treasure Hunt Adventure");
            System.out.println("1. Start Game");
            System.out.println("2. Scoreboard");
            System.out.println("3. Exit");

            System.out.print("Option Select: ");
            String input = scanner.nextLine();

            if (input.equals("1")) {
                startGame();
            } else if (input.equals("2")) {
                showScoreboard();
            } else if (input.equals("3")) {
                break;
            } else {
                System.out.println("Please enter 1, 2, or 3.");
            }
        }
    }

    private void startGame() { // oyunun baslangıç ekranı. Kullanıcı adı alır ve level 1'i başlatır. Daha sonra oyuncu isterse level 2 ye geçiş yapar
        String username;
        while (true) {
            System.out.print("Enter username: ");
            username = scanner.nextLine();
            if (username.length() == 0 || username.indexOf(' ') != -1) {
                System.out.println("kullanici adi bosluk iceremez. lutfen tekrar dene.");
                continue;
            }
            break;
        }

        KorekogluYamanPlayer player = new KorekogluYamanPlayer(username);

        System.out.println("Starting Level 1...");
        KorekogluYamanLinkedlist board = new KorekogluYamanLinkedlist();
        board.generateBoard(30, false);
        board.printBoard();
        playLevel(player, board, "level1");

        System.out.print("Do you want to continue to Level 2? (yes or no): "); // level 2 ye geçiş yapma seçeneğinin olduğu kısım
        String answer = scanner.nextLine();
        if (answer.equalsIgnoreCase("yes")) {
            player.score = 0;
            System.out.println("Starting Level 2...");
            KorekogluYamanMultiLinkedList board2 = new KorekogluYamanMultiLinkedList();
            board2.generateBoard(30);
            board2.printBoard();
            playLevel2(player, board2);
        }
    }

    private void playLevel(KorekogluYamanPlayer player, KorekogluYamanLinkedlist board, String level) {
        // level 1'i çalıştırır. Oyuncu zar atar, karelere ilerler, puan toplar.
        // her adımda node'un türüne göre puan kazanılır veya kaybedilir. Oyun sonunda skor kaydedilir.
        Random random = new Random();
        KorekogluYamanNode temp = board.head;
        KorekogluYamanNode current = null;
        int currentStep = 0;
        int stepCount = 0;

        while (temp != null) {
            System.out.println("Press Enter for roll the dice...");
            scanner.nextLine();
            int dice = random.nextInt(6) + 1;
            System.out.println("Rolled: " + dice);

            int remainingSteps = 30 - stepCount;
            if (dice > remainingSteps) {
                break;
            }

            for (int i = 0; i < dice && temp != null; i++) {
                current = temp;
                temp = temp.next;
                currentStep++;
                stepCount++;
            }

            if (current == null) {
                break;
            }

            System.out.println("Landed on: [" + currentStep + "] " + current.type + " (Points: " + current.points + ")");
            player.addScore(current.points);
            System.out.println("Total Score: " + player.getScore());

            if (stepCount == 30) {
                break;
            }
        }

        System.out.println("Finished " + level + "! Total Score: " + player.getScore());
        saveScore(player.getUsername(), level, player.getScore());
    }

    private void playLevel2(KorekogluYamanPlayer player, KorekogluYamanMultiLinkedList board) {
        //Level 2 oyun döngüsüdür. Move Forward / Backward gibi özel kutularla çalışır.
        // Atlamalı kutulara denk gelindiğinde oyuncu zıplatılır.
        // Skorlar toplanır ve oyun bitince kaydedilir.
        Random random = new Random();
        KorekogluYamanMultiNode current = board.head;
        int position = -1;

        while (current != null && position < board.nodes.length) {
            System.out.println("Press Enter for roll the dice...");
            scanner.nextLine();
            int dice = random.nextInt(6) + 1;
            System.out.println("Rolled: " + dice);

            int remainingSteps = board.nodes.length - (position + 1);
            if (dice > remainingSteps) {
                System.out.println("You rolled past the end of the board. Game ends.");
                break;
            }

            for (int i = 0; i < dice; i++) {
                current = (position == -1) ? board.head : current.next;
                position++;
            }

            if (current.type.contains("Move") && current.goToNode != null) {
                int fromPosition = position;
                KorekogluYamanMultiNode jumpedNode = current.goToNode;
                int toPosition = findNodeIndex(board, jumpedNode);

                System.out.print("Landed on: [" + (fromPosition + 1) + "] " + current.type
                        + " (Jump to: " + (toPosition + 1) + "), ");
                System.out.print("[" + (toPosition + 1) + "] " + jumpedNode.type);

                if (!(jumpedNode.type.equals("Move Forward") || jumpedNode.type.equals("Move Backward"))) {
                    System.out.print(" (Points: " + jumpedNode.points + ")");
                } else if (jumpedNode.targetIndex != -1) {
                    System.out.print(" (Jump to: " + (jumpedNode.targetIndex + 1) + ")");
                }
                System.out.println();

                jumpedNode.visited = true;
                player.addScore(jumpedNode.points);
                System.out.println("Total Score: " + player.getScore());

                current = jumpedNode;
                position = toPosition;
            } else {
                visitNode(player, current, position);
            }

            if (position == board.nodes.length - 1) {
                break;
            }
        }

        System.out.println("Finished Level 2! Total Score: " + player.getScore());
        saveScore(player.getUsername(), "level2", player.getScore());
    }

    private void visitNode(KorekogluYamanPlayer player, KorekogluYamanMultiNode node, int index) {
        // oyuncu level 2 de normal bir kareye denk geldiğinde çağrılır
        // puana göre skor eklenir node visited true olarak değiştirilir
        node.visited = true;

        System.out.print("Landed on: [" + (index + 1) + "] " + node.type);
        if (node.type.equals("Move Forward") || node.type.equals("Move Back")) {
            if (node.targetIndex != -1) {
                System.out.print(" (Jump to: " + (node.targetIndex + 1) + ")");
            }
        } else {
            System.out.print(" (Points: " + node.points + ")");
        }
        System.out.println();

        player.addScore(node.points);
        System.out.println("Total Score: " + player.getScore());
    }

    private int findNodeIndex(KorekogluYamanMultiLinkedList board, KorekogluYamanMultiNode node) {
        // Belirli bir KorekogluYamanMultiNode'un listedeki index'ini bulur.Geriye dizideki sırasını döner.
        for (int i = 0; i < board.nodes.length; i++) {
            if (board.nodes[i] == node) {
                return i;
            }
        }
        return -1;
    }

    private void saveScore(String username, String level, int score) {
        // skoru score.txt dosyasına yazar. Dosya yoksa oluşturur.
        try {
            String userHome = System.getProperty("user.home");
            String path = userHome + File.separator + "Desktop" + File.separator + "score.txt";
            BufferedWriter writer = new BufferedWriter(new FileWriter(path, true));
            writer.write(username + ", " + level + ", " + score);
            writer.newLine();
            writer.close();
            System.out.println("Score saved successfully to Desktop.");
        } catch (IOException e) {
            System.out.println("Error writing to score file.");
            e.printStackTrace();
        }
    }

    private void showScoreboard() {
        // spesifik bir kullanıcı adı için score.txt dosyasını okur .KorekogluYamanBSTree kullanarak skorları sıralar. En iyi ve en kötü skorları gösterir.
        System.out.print("Enter username to view scoreboard: ");
        String username = scanner.nextLine();

        KorekogluYamanBSTree tree = new KorekogluYamanBSTree();

        try {
            String userHome = System.getProperty("user.home");
            String path = userHome + File.separator + "Desktop" + File.separator + "score.txt";
            BufferedReader reader = new BufferedReader(new FileReader(path));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3 && parts[0].equals(username)) {
                    int score = Integer.parseInt(parts[2].trim());
                    tree.insert(score, parts[0], parts[1]);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading score file.");
            e.printStackTrace();
            return;
        }

        if (tree.isEmpty()) {
            System.out.println("No scores found for user: " + username);
            return;
        }

        System.out.println("\nUsername : " + username);
        System.out.print("All the scores : ");
        tree.inorder();
        System.out.println("Best score : " + tree.findMax());
        System.out.println("Worst score : " + tree.findMin());
    }

    public static void main(String[] args) {
        KorekogluYamanMenu menu = new KorekogluYamanMenu();
        menu.start();
    }
}
