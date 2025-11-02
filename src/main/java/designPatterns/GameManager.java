package designPatterns;

// GameManager.java
public class GameManager {

    // 1. Adım: Tek örneği tutacak statik değişken
    private static GameManager instance;

    // 2. Adım: Dışarıdan new yapılmasın diye private constructor
    private GameManager() {
        System.out.println("GameManager oluşturuldu!");
    }

    // 3. Adım: Nesneyi döndüren public metot
    public static GameManager getInstance() {
        if (instance == null) { // Nesne yoksa oluştur
            instance = new GameManager();
        }
        return instance;
    }

    public void startGame() {
        System.out.println("Oyun başladı!");
    }

    public void endGame() {
        System.out.println("Oyun bitti!");
    }
}
