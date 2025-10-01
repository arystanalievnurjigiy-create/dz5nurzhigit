
class Hero {
    private int health;
    private int damage;
    private String superAbility;

    public Hero(int health, int damage, String superAbility) {
        this.health = health;
        this.damage = damage;
        this.superAbility = superAbility;
    }

    public Hero(int health, int damage) {
        this.health = health;
        this.damage = damage;
        this.superAbility = "Нет способности"; // значение по умолчанию
    }

    // Геттеры
    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public String getSuperAbility() {
        return superAbility;
    }
}


// Класс Босса
class Boss {
    private int health;
    private int damage;
    private String defenseType;

    // Геттеры
    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public String getDefenseType() {
        return defenseType;
    }

    // Сеттеры
    public void setHealth(int health) {
        this.health = health;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setDefenseType(String defenseType) {
        this.defenseType = defenseType;
    }
}

public class Main {
    public static void main(String[] args) {
        // Создаем босса
        Boss boss = new Boss();
        boss.setHealth(1000);
        boss.setDamage(80);
        boss.setDefenseType("Магическая защита");

        System.out.println("=== БОСС ===");
        System.out.println("Здоровье: " + boss.getHealth());
        System.out.println("Урон: " + boss.getDamage());
        System.out.println("Тип защиты: " + boss.getDefenseType());

        Hero[] heroes = createHeroes();

        System.out.println("\n=== ГЕРОИ ===");
        for (int i = 0; i < heroes.length; i++) {
            System.out.println("Герой " + (i + 1) + ":");
            System.out.println("Здоровье: " + heroes[i].getHealth());
            System.out.println("Урон: " + heroes[i].getDamage());
            System.out.println("Суперспособность: " + heroes[i].getSuperAbility());
            System.out.println("--------------------");
        }
    }

    public static Hero[] createHeroes() {
        Hero hero1 = new Hero(300, 50, "Огненный шар");
        Hero hero2 = new Hero(250, 40); // без суперспособности
        Hero hero3 = new Hero(400, 60, "Ледяная стрела");

        return new Hero[]{hero1, hero2, hero3};
    }
}
