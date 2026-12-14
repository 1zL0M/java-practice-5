package task2;

import task1.Employee;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Warrior warrior1 = new Warrior("Ogre", 100);
        Warrior warrior2 = new Warrior("karlik", 1);

        Mage mage1 = new Mage("Pendalf", 100, 100);
        Mage mage2 = new Mage("rumpelstiltskin", 50, 1000);

        Arena arena = new Arena();
        arena.addParticipant(warrior1);
        arena.addParticipant(warrior2);
        arena.addParticipant(mage1);
        arena.addParticipant(mage2);

        arena.startBattle();

        ArrayList<Character> Uchastniki = arena.getUchastniki();
        String name = Uchastniki.get(0).getName();
        double health = Uchastniki.get(0).getHealth();

        System.out.println("Последний выжЫвший: " + "Имя - " + name + ", " + "ХП - " + health);
        System.out.println("Всего  драчек: "  + Arena.getTotalBattles());
    }
}