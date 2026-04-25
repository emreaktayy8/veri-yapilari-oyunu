import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.ArrayList;

public class Game {
    private Village[] villages;          // Köyler dizisi
    private Inventory inventory;         // Oyuncu envanteri
    private Queue<Village> villageQueue; // Kurtarılacak köyler kuyruğu
    private Scanner scanner;             // Kullanıcı girişi için

    public Game() {
        villages = new Village[7];
        inventory = new Inventory();
        villageQueue = new LinkedList<>();
        scanner = new Scanner(System.in);
        initializeGame();
    }

    private void initializeGame() {
        // Köyleri başlat
        villages[0] = new Village("Başlangıç Köyü");
        villages[1] = new Village("Orman Köyü");
        villages[2] = new Village("Dağ Köyü");
        villages[3] = new Village("Çöl Köyü");
        villages[4] = new Village("Buz Köyü");
        villages[5] = new Village("Volkan Köyü");
        villages[6] = new Village("Son Köy");

        // Köylere eşyaları ekle
        addItemsToVillages();

        // Köyleri kuyruğa ekle
        for (Village village : villages) {
            villageQueue.add(village);
        }
    }

    private void addItemsToVillages() {
        // Köy 1
        villages[0].addItem(new Item("Tahta Kılıç"));
        villages[0].addItem(new Item("Elma"));
        villages[0].addItem(new Item("Harita"));

        // Köy 2
        villages[1].addItem(new Item("Demir Kılıç"));
        villages[1].addItem(new Item("İksir"));
        villages[1].addItem(new Item("Altın"));

        // Köy 3
        villages[2].addItem(new Item("Balta"));
        villages[2].addItem(new Item("Ekmek"));
        villages[2].addItem(new Item("Kalkan"));

        // Köy 4
        villages[3].addItem(new Item("Çelik Kılıç"));
        villages[3].addItem(new Item("Su"));
        villages[3].addItem(new Item("Mücevher"));
        villages[3].addItem(new Item("Ateş Kılıcı"));

        // Köy 5
        villages[4].addItem(new Item("Buz Kılıcı"));
        villages[4].addItem(new Item("Kış İksiri"));
        villages[4].addItem(new Item("Buz Kalkanı"));

        // Köy 6
        villages[5].addItem(new Item("Lav Kalkanı"));
        villages[5].addItem(new Item("Ateş İksiri"));
        villages[5].addItem(new Item("Efsanevi Kılıç"));
        villages[5].addItem(new Item("Güç İksiri"));

        // Köy 7
        villages[6].addItem(new Item("Efsanevi Kılıç"));
        villages[6].addItem(new Item("Güç İksiri"));
    }

    public void start() {
        System.out.println("Köy Kurtarma Oyununa Hoş Geldiniz!");
        System.out.println("\nOyun Hakkında:");
        System.out.println("1. 7 köyü sırayla kurtarmanız gerekiyor.");
        System.out.println("2. Her köyde farklı eşyalar bulunuyor.");
        System.out.println("3. Envanterinizde en fazla 10 eşya taşıyabilirsiniz.");
        System.out.println("4. Envanterden eşya çıkarma yığın (stack) davranışına göre çalışır.");
        System.out.println("   - En son eklenen eşya ilk çıkarılır (LIFO - Last In First Out)");
        System.out.println("\nSon 3 Köy İçin Gerekli Eşyalar:");
        System.out.println("1. Buz Köyü:");
        System.out.println("   - Balta (Dağ Köyü'nde bulunur)");
        System.out.println("   - İksir (Orman Köyü'nde bulunur)");
        System.out.println("2. Volkan Köyü:");
        System.out.println("   - Ateş Kılıcı (Çöl Köyü'nde bulunur)");
        System.out.println("   - Kalkan (Dağ Köyü'nde bulunur)");
        System.out.println("3. Son Köy:");
        System.out.println("   - Efsanevi Kılıç (Son Köy'de bulunur)");
        System.out.println("   - Güç İksiri (Son Köy'de bulunur)");
        System.out.println("\nÖnemli İpuçları:");
        System.out.println("- Bu özel eşyaları kaybetmemeye dikkat edin!");
        System.out.println("- Envanteriniz doluysa, son eklenen eşyayı çıkarın.");
        System.out.println("- İlerlemeyi Göster (5) menüsünden gerekli eşyaların durumunu kontrol edin.");

        while (!villageQueue.isEmpty()) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Buffer temizleme

            switch (choice) {
                case 1:
                    if (!villageQueue.isEmpty()) {
                        rescueVillage(villageQueue.peek());
                    }
                    break;
                case 2:
                    inventory.displayItems();
                    break;
                case 3:
                    System.out.println("En son eklenen eşya çıkarılıyor...");
                    Item removedItem = inventory.pop();
                    if (removedItem != null) {
                        System.out.println(removedItem.getName() + " envanterden çıkarıldı.");
                        if (isSpecialItem(removedItem.getName())) {
                            System.out.println("Dikkat! Özel bir eşyayı çıkardınız!");
                            System.out.println("Bu eşyaya daha sonra ihtiyacınız olabilir.");
                        }
                    }
                    break;
                case 4:
                    searchItem();
                    break;
                case 5:
                    showProgress();
                    break;
                case 6:
                    showProgressDetails();
                    break;
                case 7:
                    System.out.println("Oyundan çıkılıyor...");
                    return;
                default:
                    System.out.println("Geçersiz seçim!");
            }
        }

        System.out.println("Tebrikler! Tüm köyleri kurtardınız!");
    }

    private void displayMenu() {
        System.out.println("\n=== MENÜ ===");
        System.out.println("1. Köyü Kurtar");
        System.out.println("2. Envanteri Göster");
        System.out.println("3. Envanterden Son Eklenen Eşyayı Çıkar (Yığın Davranışı)");
        System.out.println("4. Eşya Ara");
        System.out.println("5. İlerlemeyi Göster");
        System.out.println("6. Detaylı İlerleme Raporu");
        System.out.println("7. Çıkış");
        System.out.println("\nÖnemli Hatırlatma:");
        System.out.println("- Son 3 köy için gerekli eşyaları saklayın!");
        System.out.println("- Envanteriniz doluysa son eklenen eşyayı çıkarın (3 numaralı menü).");
        System.out.print("Seçiminiz: ");
    }

    private void rescueVillage(Village village) {
        if (village.isRescued()) {
            System.out.println(village.getName() + " zaten kurtarılmış!");
            return;
        }

        // Son 3 köy için özel kontroller
        if (village.getName().equals("Buz Köyü")) {
            if (!inventory.hasItem("Balta") || !inventory.hasItem("İksir")) {
                System.out.println("Buz Köyü'nü kurtarmak için Balta ve İksir gerekiyor!");
                System.out.println("Envanterinizde bu eşyalar yoksa, köyü kurtaramazsınız.");
                return;
            }
            System.out.println("Buz Köyü'nü kurtarmak için Balta ve İksir kullanılacak.");
            System.out.println("Devam etmek istiyor musunuz? (E/H)");
            String choice = scanner.nextLine().toUpperCase();
            if (choice.equals("E")) {
                if (inventory.useItem("Balta") && inventory.useItem("İksir")) {
                    System.out.println("Balta ve İksir kullanıldı!");
                } else {
                    System.out.println("Eşyalar kullanılamadı!");
                    return;
                }
            } else {
                System.out.println("Köy kurtarma işlemi iptal edildi.");
                return;
            }
        } else if (village.getName().equals("Volkan Köyü")) {
            if (!inventory.hasItem("Ateş Kılıcı") || !inventory.hasItem("Kalkan")) {
                System.out.println("Volkan Köyü'nü kurtarmak için Ateş Kılıcı ve Kalkan gerekiyor!");
                System.out.println("Envanterinizde bu eşyalar yoksa, köyü kurtaramazsınız.");
                return;
            }
            System.out.println("Volkan Köyü'nü kurtarmak için Ateş Kılıcı ve Kalkan kullanılacak.");
            System.out.println("Devam etmek istiyor musunuz? (E/H)");
            String choice = scanner.nextLine().toUpperCase();
            if (choice.equals("E")) {
                if (inventory.useItem("Ateş Kılıcı") && inventory.useItem("Kalkan")) {
                    System.out.println("Ateş Kılıcı ve Kalkan kullanıldı!");
                } else {
                    System.out.println("Eşyalar kullanılamadı!");
                    return;
                }
            } else {
                System.out.println("Köy kurtarma işlemi iptal edildi.");
                return;
            }
        } else if (village.getName().equals("Son Köy")) {
            if (!inventory.hasItem("Efsanevi Kılıç") || !inventory.hasItem("Güç İksiri")) {
                System.out.println("Son Köy'ü kurtarmak için Efsanevi Kılıç ve Güç İksiri gerekiyor!");
                System.out.println("Envanterinizde bu eşyalar yoksa, köyü kurtaramazsınız.");
                return;
            }
            System.out.println("Son Köy'ü kurtarmak için Efsanevi Kılıç ve Güç İksiri kullanılacak.");
            System.out.println("Devam etmek istiyor musunuz? (E/H)");
            String choice = scanner.nextLine().toUpperCase();
            if (choice.equals("E")) {
                if (inventory.useItem("Efsanevi Kılıç") && inventory.useItem("Güç İksiri")) {
                    System.out.println("Efsanevi Kılıç ve Güç İksiri kullanıldı!");
                } else {
                    System.out.println("Eşyalar kullanılamadı!");
                    return;
                }
            } else {
                System.out.println("Köy kurtarma işlemi iptal edildi.");
                return;
            }
        }

        // Köyü kurtar
        village.setRescued(true);
        System.out.println(village.getName() + " başarıyla kurtarıldı!");

        // Köyden eşyaları eklemeye çalış (envanter doluysa uyarı ver, köy yine de kurtarılır)
        collectItemsFromVillage(village);

        // Köyü kuyruktan çıkar
        villageQueue.poll();
    }

    private void collectItemsFromVillage(Village village) {
        ArrayList<Item> items = village.getAllItems();
        for (Item item : items) {
            if (!inventory.push(item)) {
                System.out.println("Envanter dolu! Bazı eşyalar alınamadı.");
                System.out.println("Envanterden eşya çıkarmak için 3 numaralı menüyü kullanın.");
                break;
            }
        }
    }

    private void useItem() {
        System.out.print("Kullanmak istediğiniz eşyanın adını girin: ");
        String itemName = scanner.nextLine();
        inventory.useItem(itemName);
    }

    private void searchItem() {
        System.out.print("Aramak istediğiniz eşyanın adını girin: ");
        String itemName = scanner.nextLine();
        if (inventory.hasItem(itemName)) {
            System.out.println("Eşya envanterinizde bulunuyor.");
        } else {
            System.out.println("Eşya envanterinizde bulunmuyor.");
        }
    }

    private void showProgress() {
        System.out.println("\n=== OYUN DURUMU ===");
        System.out.println("Kurtarılacak Köyler:");
        for (Village village : villages) {
            System.out.println(village.getName() + ": " + (village.isRescued() ? "Kurtarıldı" : "Kurtarılmadı"));
        }

        System.out.println("\nÖzel Köyler İçin Gerekli Eşyalar:");
        System.out.println("1. Buz Köyü için:");
        System.out.println("   - Balta: " + (inventory.hasItem("Balta") ? "✓ Envanterde" : "✗ Eksik"));
        System.out.println("   - İksir: " + (inventory.hasItem("İksir") ? "✓ Envanterde" : "✗ Eksik"));
        
        System.out.println("2. Volkan Köyü için:");
        System.out.println("   - Ateş Kılıcı: " + (inventory.hasItem("Ateş Kılıcı") ? "✓ Envanterde" : "✗ Eksik"));
        System.out.println("   - Kalkan: " + (inventory.hasItem("Kalkan") ? "✓ Envanterde" : "✗ Eksik"));
        
        System.out.println("3. Son Köy için:");
        System.out.println("   - Efsanevi Kılıç: " + (inventory.hasItem("Efsanevi Kılıç") ? "✓ Envanterde" : "✗ Eksik"));
        System.out.println("   - Güç İksiri: " + (inventory.hasItem("Güç İksiri") ? "✓ Envanterde" : "✗ Eksik"));

        System.out.println("\nMevcut Köydeki Eşyalar:");
        if (!villageQueue.isEmpty()) {
            villageQueue.peek().displayItems();
        }
    }

    private boolean isSpecialItem(String itemName) {
        return itemName.equals("Balta") || 
               itemName.equals("İksir") || 
               itemName.equals("Ateş Kılıcı") || 
               itemName.equals("Kalkan") || 
               itemName.equals("Efsanevi Kılıç") || 
               itemName.equals("Güç İksiri");
    }

    // Oyun içi ilerleme kontrolü için 3 soruya cevap veren metod
    private void showProgressDetails() {
        System.out.println("\n=== OYUN İLERLEME DETAYLARI ===");
        
        // 1. Soru: Kurtarılması gereken köyler hangileridir?
        System.out.println("\n1. Kurtarılması Gereken Köyler:");
        for (Village village : villages) {
            if (!village.isRescued()) {
                System.out.println("- " + village.getName());
            }
        }

        // 2. Soru: Şu an hangi köydeyim ve hangilerini kurtardım?
        System.out.println("\n2. Köy Durumu:");
        if (!villageQueue.isEmpty()) {
            System.out.println("Şu anki köy: " + villageQueue.peek().getName());
        }
        System.out.println("\nKurtarılan Köyler:");
        for (Village village : villages) {
            if (village.isRescued()) {
                System.out.println("✓ " + village.getName());
            }
        }

        // 3. Soru: Hangi köyde hangi envanterler var?
        System.out.println("\n3. Köylerdeki Eşyalar:");
        for (Village village : villages) {
            System.out.println("\n" + village.getName() + ":");
            village.displayItems();
        }
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
} 