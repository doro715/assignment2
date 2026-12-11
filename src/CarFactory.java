import java.util.Random;

public class CarFactory {
    private static final Random random = new Random();

    public static Car createRandomCar() {

        Car car;
        if (random.nextBoolean()) {
            car = new Volvo240();
        } else {
            car = new Saab95();
        }
        int margin = 20;
        int maxX = CarView.X - Config.CAR_WIDTH;
        int maxY = CarView.Y - Config.PANEL_HEIGHT - Config.CAR_HEIGHT;
        int x = margin + random.nextInt(maxX - 2 * margin + 1);
        int y = margin + random.nextInt(maxY - 2 * margin + 1);
        car.setPosition(x, y);

        return car;
    }
}
