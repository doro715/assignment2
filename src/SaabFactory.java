public class SaabFactory implements CarFactory {
    @Override
    public Car createCar() {
        return new Saab95(); 
    }
}
