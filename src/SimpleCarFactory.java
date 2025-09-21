public class SimpleCarFactory {
    public static Car create(String type){
        if(type.equalsIgnoreCase("sport")){
            return new SportCar();
        } else if(type.equalsIgnoreCase("offroad")){
            return new OffRoadCar();
        } else {
            return null;
        }
    }
}
