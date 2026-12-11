void main() {
//    The list of cars is created here and shared with others
    ArrayList<Car> cars = new ArrayList<>();
    cars.add(new Volvo240());
    Saab95 saab = new Saab95();
    saab.setPosition(0, 200);
    cars.add(saab);

    // Instance of this class
    CarController cc = new CarController(cars);


    CarView view = new CarView("CarSim 1.0", cc, cars);
    cc.setObserver(view.drawPanel);
//    call the TimeLoop
    TimeLoop timeLoop = new TimeLoop(cars, CarView.X, CarView.Y - 240);
    timeLoop.startTimer();

}