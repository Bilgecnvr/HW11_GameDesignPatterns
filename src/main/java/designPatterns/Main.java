// Main.java
public class Main {
    public static void main(String[] args) {

        // Singleton: Tek GameManager nesnesi
        GameManager manager1 = GameManager.getInstance();
        GameManager manager2 = GameManager.getInstance();

        // Aynı nesne mi?
        System.out.println("İki GameManager aynı mı? " + (manager1 == manager2));

        manager1.startGame();

        // Builder: Oyun karakteri oluşturma
        GameCharacter hero = new GameCharacter.GameCharacterBuilder()
                .setName("Artemis")
                .setType("Okçu")
                .setHealth(100)
                .setPower(75)
                .build();

        System.out.println(hero);

        manager1.endGame();
    }
}
