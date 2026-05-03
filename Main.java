class Vehicle{
    private int id;
    int wheel;
    protected String brand;

    public Vehicle(int wheel, String brand){
        this.brand = brand;
        this.wheel = wheel;
    }

    public final void engine(){
        IO.println("engine check.");
    }

    public static void info(){
        IO.println("common vehicle.");
    }

    public void Go(){
        IO.println("my car has " + wheel + " wheels and its a " + brand);
    }
}

class Car extends Vehicle{
    int doors;
    public Car(int wheel, String brand, int doors){
        super(wheel, brand);
        this.doors = doors;
        }
        @Override
    public void Go(){
        IO.println("the " + brand + " with " + doors + " doors");
    }
    public static void info(){
        IO.println("this is a car.");
    }
}

class Electricar extends Car{
    int battery;
    public Electricar(int wheel, String brand, int doors, int battery){
        super(wheel, brand, doors);
        this.battery = battery;
    }
    @Override
    public void Go(){
        IO.println("the " + brand + " with " + battery + " % charge");
    }
}

class motorbike extends Vehicle{
    public motorbike(int wheel, String brand){
        super(wheel, brand);
    }
    public void Do(){
        IO.println("this is a 2 wheeler");
    }
}

