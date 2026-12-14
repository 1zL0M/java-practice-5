package task2;

abstract class Character {
    private String name;
    private double health;

    Character(String name, int health ){
        this.name = name;
        this.health = health;
    }

    public String getName(){
        return name;
    }
    public double getHealth(){
        return health;
    }

    public void setHealth(double health){
        this.health = health;
    }


    abstract void attack (Character target);

    public boolean isAlive(){
        return health > 0;

    };

};