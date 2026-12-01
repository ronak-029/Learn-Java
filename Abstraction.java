
public class Abstraction {
    public static void main(String[] args) {
        Car c = new EvCar();
        c.start();
        c.accelerate();
        c.brake();
    }
}

abstract class Car{
    void start(){
        System.out.println("Car is Startesd");
    }
   abstract void accelerate();

    void brake(){
        System.out.println("Stop the car useing brake .");
    }
}

class FullCar extends Car{
    void accelerate(){
        System.out.println("Fual car is accelerate .");
    }
}

class EvCar extends Car{
    void accelerate(){
        System.out.println("EV car is accelerate .");
    }
}

