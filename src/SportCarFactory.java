public class SportCarFactory implements CarFactory {
    public Car createCar() {
        return new SportCar();
    }
    public Engine createEngine() {
        return new SportEngine();
    }
}
