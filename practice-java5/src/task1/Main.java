package task1;

public class Main {
    public static void main(String[] args){
        Employee chel1 = new Employee("danya", 0.5);
        Employee chel2 = new Employee("Gleb", 100000000);
        Employee chel3 = new Employee("Leha", -1000);

        HRManager chel4 = new HRManager("rapinskiy");

        chel4.applySalaryChange(chel1);
        chel4.applySalaryChange(chel2);
        chel4.applySalaryChange(chel3);

        System.out.println(chel1.getStatus());
        System.out.println(chel2.getStatus());
        System.out.println(chel3.getStatus());
    }



}
