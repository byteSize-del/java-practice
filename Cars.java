class Vehicle {
    void start(){
        System.out.println("Vehicle is Starting.....");
    }

    void stop(){
        System.out.println("Vehicle is Stoping.....");
    }
}

class Car extends Vehicle {
    void honk(){
        System.out.println("Vehicle is Honking......");
    }
}

public  class Cars{
    public static void main(String[] args){
        Car mycar = new Car();
        mycar.start();
        mycar.honk();
        mycar.stop();
    }
}