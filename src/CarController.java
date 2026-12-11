import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in an appropriate manner by
 * modifying the model state and the updating the view.
 * This only handles with user input: each button calls one method.
 */

public class CarController implements CarControlListener {
    private final ArrayList<Car> cars;
    private CarObserver observer;
    public void setObserver(CarObserver observer) {
        this.observer = observer;
    }
    public CarController(ArrayList<Car> cars) {
        this.cars = cars;
    }


    @Override
    public void onGas(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car: cars) {
            car.gas(gas);
        }

    }

    @Override
    public void onBrake(int amount) {
        double brake = ((double) amount) / 100;
        for (Car car: cars) {
            car.brake(brake);
        }

    }

    @Override
    public void onTurnLeft() {
        for (Car car: cars) {
            car.turnLeft();
        }

    }

    @Override
    public void onTurnRight() {
        for (Car car: cars) {
            car.turnRight();
        }

    }

    @Override
    public void onStartEngine() {
        for (Car car: cars) {
            car.startEngine();
        }

    }

    @Override
    public void onStopEngine() {
        for (Car car: cars) {
            car.stopEngine();
        }

    }

    @Override
    public void onTurboOn() {
        for (Car car: cars) {
            if (car instanceof Turbo t) {
                t.setTurboOn();
            }
        }

    }

    @Override
    public void onTurboOff() {
        for (Car car: cars) {
            if (car instanceof Turbo t) {
                t.setTurboOff();
            }
        }

    }
    @Override
    public void onAddCar() {
        if (cars.size() < 10) {
            Car car = CarFactory.createRandomCar();
            car.addObserver(observer);
            cars.add(car);
            observer.update();
        }
    }

    @Override
    public void onRemoveCar() {
        if (!cars.isEmpty()) {
            Car car = cars.removeLast();
            car.removeObserver(observer);
            observer.update();
        }
    }

}