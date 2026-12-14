package task2;

public class Warrior extends Character{
    Warrior(String name, int health ){
        super(name, health);
    }




    public void attack(Character target){
        double damage = 15;
        double targetHealth = target.getHealth();
        if (target instanceof Warrior){
            targetHealth = targetHealth - (damage/2);
            System.out.println("Осталось ХП: " + targetHealth);
            target.setHealth(targetHealth);
        }
        else{
            targetHealth = targetHealth - damage;
            System.out.println("Осталось ХП: " + targetHealth);
            target.setHealth(targetHealth);
        }

    }
}

