import javax.swing.*;
import java.util.List;

//This handles with timer
public class TimeLoop {
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
        /* Each step, the TimerListener moves all cars in the list and tells the
         * view to update its images.
         */
        //     The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    private final Timer timer = new Timer(delay, _ -> tick());
    private final List<Car> cars;
    private final int width;
    private final int height;

    public TimeLoop(List<Car> cars, int width, int height) {
        this.cars = cars;
        this.width = width;
        this.height = height;
    }


    public void startTimer() {
        this.timer.start();
    }


    public void tick() {
        for (Car car : cars) {
            car.move();
            car.bounceOffWalls(width - Config.CAR_WIDTH, height - Config.CAR_HEIGHT);
        }
    }
}
