import java.util.ArrayList;

public class Village {
    private String name;        // Köyün adı
    private AVLTree items;      // Köydeki eşyalar
    private boolean isRescued;  // Köyün kurtarılıp kurtarılmadığı

    public Village(String name) {
        this.name = name;
        this.items = new AVLTree();
        this.isRescued = false;
    }

    public void addItem(Item item) {
        items.insert(item);
    }

    public Item removeItem(String itemName) {
        Item item = items.search(itemName);
        if (item != null) {
            items.delete(itemName);
        }
        return item;
    }

    public boolean hasItem(String itemName) {
        return items.search(itemName) != null;
    }

    public void displayItems() {
        System.out.println(name + " köyündeki eşyalar:");
        items.inorder();
    }

    // Köyden tüm eşyaları al
    public ArrayList<Item> getAllItems() {
        ArrayList<Item> allItems = new ArrayList<>();
        items.inorderToList(allItems);
        return allItems;
    }

    // Getter ve Setter metodları
    public String getName() { return name; }
    public boolean isRescued() { return isRescued; }
    public void setRescued(boolean rescued) { isRescued = rescued; }
} 