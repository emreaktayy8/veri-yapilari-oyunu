public class AVLNode {
    private Item item;        // Düğümde tutulan eşya
    private AVLNode left;     // Sol alt ağaç
    private AVLNode right;    // Sağ alt ağaç
    private int height;       // Düğümün yüksekliği

    public AVLNode(Item item) {
        this.item = item;
        this.left = null;
        this.right = null;
        this.height = 1;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public AVLNode getLeft() {
        return left;
    }

    public void setLeft(AVLNode left) {
        this.left = left;
    }

    public AVLNode getRight() {
        return right;
    }

    public void setRight(AVLNode right) {
        this.right = right;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
} 