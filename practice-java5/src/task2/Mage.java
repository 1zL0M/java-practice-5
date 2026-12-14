package task2;
import java.util.Random;
public class Mage extends Character{
    private int mana;

    Mage(String name, int health, int mana ){
        super(name, health);
        this.mana = mana;
    }

    public int getMana(){
        return mana;
    }

    public void setMana(int mana){
        this.mana = mana;
    }



    public void attack(Character target){
        double targetHealth = target.getHealth();
        Random random = new Random();
        int damage = random.nextInt(10, 26);
        if (mana < 10){
            System.out.println("Нет маны");
        }
        else{
            targetHealth = targetHealth - damage;
            mana = mana - 10;
            target.setHealth(targetHealth);
        }

    }
}