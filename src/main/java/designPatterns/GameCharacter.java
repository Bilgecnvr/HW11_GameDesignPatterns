// GameCharacter.java
public class GameCharacter {
    private String name;
    private String type;
    private int health;
    private int power;

    // Private constructor, sadece Builder erişebilsin
    private GameCharacter(GameCharacterBuilder builder) {
        this.name = builder.name;
        this.type = builder.type;
        this.health = builder.health;
        this.power = builder.power;
    }

    @Override
    public String toString() {
        return "Karakter: " + name + " (" + type + "), Sağlık: " + health + ", Güç: " + power;
    }

    // Builder iç sınıf
    public static class GameCharacterBuilder {
        private String name;
        private String type;
        private int health;
        private int power;

        public GameCharacterBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public GameCharacterBuilder setType(String type) {
            this.type = type;
            return this;
        }

        public GameCharacterBuilder setHealth(int health) {
            this.health = health;
            return this;
        }

        public GameCharacterBuilder setPower(int power) {
            this.power = power;
            return this;
        }

        // new ifadesi burada olmalı (ödev şartı)
        public GameCharacter build() {
            return new GameCharacter(this);
        }
    }
}
