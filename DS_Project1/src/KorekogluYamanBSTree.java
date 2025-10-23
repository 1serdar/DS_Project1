
public class KorekogluYamanBSTree {

    KorekogluYamanBSTNode root;

    public void insert(int score, String username, String level) {
        // yeni skor verisi alıp ağaca yerleştirir

        root = insertRec(root, score, username, level);
    }

    private KorekogluYamanBSTNode insertRec(KorekogluYamanBSTNode root, int score, String username, String level) {
        if (root == null) {
            return new KorekogluYamanBSTNode(score, username, level); //ağaç boşsa yeni düğüm oluşturur 
        }
        if (score < root.score) { // skor küçükse sol dala
            root.left = insertRec(root.left, score, username, level);
        } else {
            root.right = insertRec(root.right, score, username, level); // büyük eşitse sağ dala yerleştirir.
        }
        return root;
    }

    public void inorder() { // ağacı gezer tüm skorları kücükten büyüğe yazdırır
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(KorekogluYamanBSTNode node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.print(node.score + " (" + node.level + "), ");
            inorderRec(node.right);
        }
    }

    public String findMin() { // en düşük skoru bulan metot
        KorekogluYamanBSTNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.score + " (" + current.level + ")";
    }

    public String findMax() { // en büyük skoru bulan metot
        KorekogluYamanBSTNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.score + " (" + current.level + ")";
    }

    public boolean isEmpty() {
        return root == null;
    }
}
