# Köy Kurtarma Oyunu - Data Structures Game

Veri Yapıları kavramlarının pratik ve eğlenceli bir senaryo üzerinde uygulanmasını amaçlayan, Java tabanlı metin odaklı (text-based) macera oyunu.

## Proje Hakkında
Bu proje, teorik veri yapılarını arka planda aktif bir şekilde kullanarak, oyuncunun 7 farklı köyü sırayla kurtarmaya çalıştığı bir oyundur. Oyun içerisinde eşya toplama, çanta (envanter) kapasitesi yönetimi ve kural tabanlı ilerleme mekanikleri bulunmaktadır.

### Kullanılan Veri Yapıları
* **AVL Tree (Kendi Kendini Dengeleyen İkili Arama Ağacı):** Envanterdeki ve köylerdeki eşyaları bellekte saklamak için baştan yazılarak (scratch) entegre edilmiştir. İsme dayalı saklama yapılarak $O(\log n)$ karmaşıklığında hızlı arama (`search`), ekleme (`insert`), ve eşyaların alfabetik listelenmesi (`inorder`) sağlanmıştır.
* **Stack (Yığın - LIFO):** Oyuncunun envanteri maksimum 10 eşya kapasitelidir. Envanter dolduğunda ve eşya çıkarılması gerektiğinde "Son giren ilk çıkar" prensibiyle en son alınan eşyanın atılması sağlanmıştır.
* **Queue (Kuyruk - FIFO):** Kurtarılacak köyler sırayla bir hedef kuyruğuna dizilmiş ve doğrusal (sequential) oyun ilerlemesi kurgulanmıştır.

## Oyun Kuralları
* 7 Köy sırayla kurtarılmalıdır. 
* Oyun sonundaki zorlu köyler, önceki köylerden bulunacak özel eşyalarla kurtarılabilir (Örn: Buz Köyü için *Balta* ve *İksir*, Volkan Köyü için *Ateş Kılıcı* ve *Kalkan*).
* Çanta dolduğunda akıllıca seçim yapmalı ve gerekli olmayan eşyaları yığından çıkararak kapasite açmalısınız.

## Nasıl Çalıştırılır?

Bilgisayarınızda Java (JDK) kurulu olmalıdır. Terminal veya komut satırı (CMD) üzerinden projenin bulunduğu dizine giderek sırasıyla şu komutları çalıştırın:

1. Derleme işlemi:
```bash
javac Game.java
```

2. Oyunu başlatma:
```bash
java Game
```