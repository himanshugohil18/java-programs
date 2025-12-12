// Multilevel inheritance

class Vehicle   // super class
{
    void start()
    {
        System.out.println("Vehicle starts.");
    }
}

class Car extends Vehicle   
{
    void drive()
    {
        System.out.println("Car is driving.");
    }
}

class SportsCar extends Car   
{
    void turbo()
    {
        System.out.println("SportsCar turbo mode ON!");
    }
}

public class MultilevelInheritanceDemo
{
    public static void main(String[] args)
    {
        SportsCar sc = new SportsCar();  

        sc.start();  
        sc.drive();  
        sc.turbo();  
    }
}
