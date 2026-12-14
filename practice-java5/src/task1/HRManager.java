package task1;

import java.util.Random;



public class HRManager {


    private String name;

    HRManager(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public int rollDice(){
        Random random = new Random();
        int num = random.nextInt(1, 7);
        return num;
    }

    public void applySalaryChange(Employee employee){
        int dice = rollDice();
        if (dice == 3 || dice == 6){
            double zp = employee.getSalary();
            zp = zp * 0.8;
            employee.setSalary(zp);
            String status = name + ", " + employee.getName() + ", " + dice + ", заплата поменялась, " + zp;
            System.out.println(status);
        }
        else{
            double zp = employee.getSalary();
            employee.setSalary(zp);
            String status = name + ", " + employee.getName() + ", " + dice + ", заплата не поменялась, " + zp;
            System.out.println(status);
        }

    }

}
