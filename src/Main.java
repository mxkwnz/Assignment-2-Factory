public class Main {
    public static void main(String[] args) {
        CarFactory factory=new SportCarFactory();
        Car sportCar = factory.createCar();
        Engine sportEngine=factory.createEngine();
        sportEngine.start();
        sportCar.drive();

        factory = new OffRoadCarFactory();
        Car roadCar = factory.createCar();
        Engine roadEngine=factory.createEngine();
        roadEngine.start();
        roadCar.drive();

        System.out.println("\n");

        Car sc=SimpleCarFactory.create("sport");
        sc.drive();

        Car rc=SimpleCarFactory.create("offroad");
        rc.drive();
    }
}