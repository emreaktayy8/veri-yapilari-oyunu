import java.util.ArrayList;

public class AVLTree {
    private AVLNode root;    // Ağacın kök düğümü

    public AVLTree() {
        root = null;
    }

    // Düğümün yüksekliğini al
    private int height(AVLNode node) {
        if (node == null) return 0;
        return node.getHeight();
    }

    // Düğümün denge faktörünü hesapla
    private int getBalance(AVLNode node) {
        if (node == null) return 0;
        return height(node.getLeft()) - height(node.getRight());
    }

    // Sağa döndürme işlemi
    private AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.getLeft();
        AVLNode T2 = x.getRight();

        x.setRight(y);
        y.setLeft(T2);

        y.setHeight(Math.max(height(y.getLeft()), height(y.getRight())) + 1);
        x.setHeight(Math.max(height(x.getLeft()), height(x.getRight())) + 1);

        return x;
    }

    // Sola döndürme işlemi
    private AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.getRight();
        AVLNode T2 = y.getLeft();

        y.setLeft(x);
        x.setRight(T2);

        x.setHeight(Math.max(height(x.getLeft()), height(x.getRight())) + 1);
        y.setHeight(Math.max(height(y.getLeft()), height(y.getRight())) + 1);

        return y;
    }

    // Yeni eşya ekle
    public void insert(Item item) {
        root = insertRec(root, item);
    }

    private AVLNode insertRec(AVLNode node, Item item) {
        if (node == null) {
            return new AVLNode(item);
        }

        if (item.getName().compareTo(node.getItem().getName()) < 0) {
            node.setLeft(insertRec(node.getLeft(), item));
        } else if (item.getName().compareTo(node.getItem().getName()) > 0) {
            node.setRight(insertRec(node.getRight(), item));
        } else {
            return node;
        }

        node.setHeight(1 + Math.max(height(node.getLeft()), height(node.getRight())));

        int balance = getBalance(node);

        // Sol Sol Durumu
        if (balance > 1 && item.getName().compareTo(node.getLeft().getItem().getName()) < 0) {
            return rightRotate(node);
        }

        // Sağ Sağ Durumu
        if (balance < -1 && item.getName().compareTo(node.getRight().getItem().getName()) > 0) {
            return leftRotate(node);
        }

        // Sol Sağ Durumu
        if (balance > 1 && item.getName().compareTo(node.getLeft().getItem().getName()) > 0) {
            node.setLeft(leftRotate(node.getLeft()));
            return rightRotate(node);
        }

        // Sağ Sol Durumu
        if (balance < -1 && item.getName().compareTo(node.getRight().getItem().getName()) < 0) {
            node.setRight(rightRotate(node.getRight()));
            return leftRotate(node);
        }

        return node;
    }

    // Eşya ara
    public boolean search(String itemName) {
        return searchRec(root, itemName);
    }

    private boolean searchRec(AVLNode node, String itemName) {
        if (node == null) return false;
        if (node.getItem().getName().equals(itemName)) return true;
        if (itemName.compareTo(node.getItem().getName()) < 0)
            return searchRec(node.getLeft(), itemName);
        else
            return searchRec(node.getRight(), itemName);
    }

    // Eşya sil
    public void delete(String itemName) {
        root = deleteRec(root, itemName);
    }

    private AVLNode deleteRec(AVLNode node, String itemName) {
        if (node == null) return null;
        if (itemName.compareTo(node.getItem().getName()) < 0)
            node.setLeft(deleteRec(node.getLeft(), itemName));
        else if (itemName.compareTo(node.getItem().getName()) > 0)
            node.setRight(deleteRec(node.getRight(), itemName));
        else {
            // Tek çocuk veya hiç çocuk yok
            if (node.getLeft() == null)
                return node.getRight();
            else if (node.getRight() == null)
                return node.getLeft();
            // İki çocuklu düğüm
            AVLNode temp = minValueNode(node.getRight());
            node.setItem(temp.getItem());
            node.setRight(deleteRec(node.getRight(), temp.getItem().getName()));
        }
        // Yükseklik güncelle
        node.setHeight(1 + Math.max(height(node.getLeft()), height(node.getRight())));
        // AVL dengeleme
        int balance = getBalance(node);
        // Sol Sol
        if (balance > 1 && getBalance(node.getLeft()) >= 0)
            return rightRotate(node);
        // Sol Sağ
        if (balance > 1 && getBalance(node.getLeft()) < 0) {
            node.setLeft(leftRotate(node.getLeft()));
            return rightRotate(node);
        }
        // Sağ Sağ
        if (balance < -1 && getBalance(node.getRight()) <= 0)
            return leftRotate(node);
        // Sağ Sol
        if (balance < -1 && getBalance(node.getRight()) > 0) {
            node.setRight(rightRotate(node.getRight()));
            return leftRotate(node);
        }
        return node;
    }

    // En küçük değerli düğümü bul
    private AVLNode minValueNode(AVLNode node) {
        AVLNode current = node;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }

    // Sıralı gezinme
    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(AVLNode node) {
        if (node != null) {
            inorderRec(node.getLeft());
            System.out.println(node.getItem());
            inorderRec(node.getRight());
        }
    }

    // Sıralı gezinme ile eşyaları listeye ekle
    public void inorderToList(ArrayList<Item> items) {
        inorderToListRec(root, items);
    }

    private void inorderToListRec(AVLNode node, ArrayList<Item> items) {
        if (node != null) {
            inorderToListRec(node.getLeft(), items);
            items.add(node.getItem());
            inorderToListRec(node.getRight(), items);
        }
    }

    // En son eklenen eşyayı bul
    public Item getLastItem() {
        if (root == null) {
            return null;
        }
        AVLNode current = root;
        while (current.getRight() != null) {
            current = current.getRight();
        }
        return current.getItem();
    }
} 