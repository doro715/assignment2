//CarView only know this interface
public interface CarControlListener {
    void onGas(int amount);
    void onBrake(int amount);
    void onTurnLeft();
    void onTurnRight();
    void onStartEngine();
    void onStopEngine();
    void onTurboOn();
    void onTurboOff();
    void onAddCar();
    void onRemoveCar();
}
