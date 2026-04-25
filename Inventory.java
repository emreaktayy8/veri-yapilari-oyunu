import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class Inventory {
    private static final int MAX_CAPACITY = 10;  // Maksimum envanter kapasitesi
    private AVLTree items;               // Envanterdeki eşyalar (AVL ağacı)
    private int currentSize;                       // Mevcut envanter boyutu
    private Stack<Item> itemStack;                  // Yığın davranışı için

    public Inventory() {
        items = new AVLTree();
        currentSize = 0;
        itemStack = new Stack<>();
    }

    // Yığın davranışı için push metodu
    public boolean push(Item item) {
        if (currentSize >= MAX_CAPACITY) {
            System.out.println("Envanter dolu! Önce bazı eşyaları çıkarmalısınız.");
            return false;
        }
        items.insert(item); // AVL ağacına ekle
        itemStack.push(item);
        currentSize++;
        System.out.println(item.getName() + " envantere eklendi.");
        return true;
    }

    // Yığın davranışı için pop metodu
    public Item pop() {
        if (itemStack.isEmpty()) {
            System.out.println("Envanterde çıkarılacak eşya yok!");
            return null;
        }
        Item item = itemStack.pop();
        items.delete(item.getName()); // Hatalı olan avlTree.delete(item); satırı düzeltildi
        currentSize--;
        System.out.println(item.getName() + " envanterden çıkarıldı.");
        return item;
    }

    // Eşya arama
    public boolean hasItem(String itemName) {
        return items.search(itemName);
    }

    // Eşya kullanma
    public boolean useItem(String itemName) {
        if (items.search(itemName)) {
            items.delete(itemName);
            itemStack.removeIf(item -> item.getName().equals(itemName));
            currentSize--;
            System.out.println(itemName + " kullanıldı ve envanterden çıkarıldı.");
            System.out.println("Güncel envanter kapasitesi: " + currentSize + "/" + MAX_CAPACITY);
            return true;
        }
        System.out.println(itemName + " envanterde bulunamadı!");
        return false;
    }

    // Envanter dolu mu kontrol et
    public boolean isFull() {
        return currentSize >= MAX_CAPACITY;
    }

    // Envanterdeki eşyaları göster
    public void displayItems() {
        System.out.println("Envanter Eşyaları (" + currentSize + "/" + MAX_CAPACITY + "):");
        items.inorder(); // AVL ağacını sıralı gez
    }

    // Mevcut envanter boyutunu döndür
    public int getCurrentSize() {
        return currentSize;
    }

    // Envanterdeki tüm eşyaları listele
    public ArrayList<Item> getAllItems() {
        ArrayList<Item> itemList = new ArrayList<>();
        items.inorderToList(itemList);
        return itemList;
    }
} 