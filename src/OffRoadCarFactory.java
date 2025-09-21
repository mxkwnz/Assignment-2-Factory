public class OffRoadCarFactory implements CarFactory {
    public Car createCar(){
        return new OffRoadCar();
    }
    public Engine createEngine(){
        return new OffRoadEngine();
    }
}
