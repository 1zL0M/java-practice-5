package task2;
import java.util.Random;

import java.util.ArrayList;

public class Arena {
    static int totalBattles;

    ArrayList<Character> uchastniki;
    Arena(){
        uchastniki = new ArrayList<>();
    }
    public void addParticipant(Character c){
        uchastniki.add(c);
    }

    public ArrayList<Character> getUchastniki(){
        return uchastniki;
    }

    static int getTotalBattles(){
        return totalBattles;
    }

    public void startBattle(){

        while (uchastniki.size() >= 2){
            Random random = new Random();
            int hodi = random.nextInt(0, uchastniki.size());
            int target = random.nextInt(0, uchastniki.size());
            if (hodi == target){
                continue;
            }
            else {
                Character fighter = uchastniki.get(hodi);
                Character targeting =  uchastniki.get(target);
                fighter.attack(targeting);
                totalBattles++;
                if (!targeting.isAlive()){
                    System.out.println("УмЭр: " + targeting.getName());
                    uchastniki.remove(targeting);
                }
            }
        }
    }
}
