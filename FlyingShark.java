//Extend the Shark class //Implement the Flyable interface
public class FlyingShark extends Shark implements Flyable {
    @Override
    public void fly() {
        System.out.println("FlyingShark is gliding through the air cus NOC!");
        System.out.println("wmwmwmwmwmwmwmwmwmwmwmwmwmwmwmwmwmwmwmwmwmwmwmw");
    }
    //+eat(Fish fish): void - inherit eat() from Shark classc
    public void eat(Flyable creature){
        System.out.println("FlyingShark caught a flying creature!");
    }

}
