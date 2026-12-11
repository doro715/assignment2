#Assignment 2: Task 2#\
## Which deviations from the MVC ideal can you identify in the original user interface? What should have been smarter, dumber or thinner?

Ideally MVC should have model holding all the rules about GUI. The VIEW only draws the model and shows widgets. The CONTROLLER only turn user inputs to model calls. 
The APPLICATION wires everything together. \

Here are deviations: 
### 1. CarApplication.java
It reached into Controllers' field. This should be instead passed through constructors. `cc.cars.add(new Volvo240());`, `cc.cars.add(saab);`, `cc.frame = new CarView("CarSim 1.0", cc);`\

So this APPLICATION should be thinner, but responsible for wiring. It creates the cars, the controller, the view and the timer, and passes them to each other through constructors.
### 2. CarController.java
1. The controller owns the state of the model: `ArrayList<Car> cars = new ArrayList<>();`\
2. Moving cars and bouncing off are supposed to be modal rules. They should not be here and respond to user input. `TimerListener.actionPerformed`: `car.move()`,
3. The controller connects with a concrete car type, which must be updated whenever a new car is added. `if (car instanceof Saab95 saab)` in `setTurboOn()` and `setTurboOff()`
4. The timer is mixed with input handling. `private final Timer timer`, `startTimer()`, inner class `TimerListener`
5. It also pushes data to the view. `frame.drawPanel.moveit(i, x, y)`, `revalidate()`, `repaint()`
CarController should be thinner, because it just needs to have a single call connected with changing the cars instead of user input handling, reference to the view and timer movement etc. 
### 3. CarView.java
Controllers' logic sits in the view All `addActionListener(e -> carC.gas(gasAmount))` etc. in `initComponents`, plus the `gasAmount` field\
The view decides which action triggers and stores input state. The controller part of MVC ends up here. \
The VIEW should be dumber, with just building up widgets and forward the clicks to interface not deciding what the class means. 
### 4. DrawPanel.java
The view has no link to the model. It only receives numbers through `moveit`. It depends on the controller to update the repaint. \
This should be dumber with no hard coded car list or positions. It should update and repaint when models tells it something changed. \
### 5. Car.java
The model can't tell anyone it changed. `Car` has no observers and no notification in `move()` or `setPosition()`
This should be smarter instead of leaving all to controller. \
With regard to which part of being smarter, dumber or thinner:
1. Model can be smarter. 
2. View can be dumber.
3. Controller can be thinner. 

## Which of these deviations did your new design in Assignment 2 address? Which did they not address?
1. CarView now depends on the `CarControlListener` interface, and the controller does not hold the view.
2. Time moved to `TimeLoop`
3. Controlled pushed to the view changed to Observer pattern. So DrawPanel repaints when notified. 
4. `CarControlListener` is added which was a controller logic in the view. 
5. DrawPanel reads `<ArrayList<car>>`instead of `Point`

### NOT ADDRESSED
1. The controller still checks the car type. `onTurboOn()` and `onTurboOff()` still use `instanceof Saab95`. If we add another car with a turbo, we have to change the controller.\
2. The model now knows about pictures. `Car.getImage()` loads a `.jpg` file. Pictures belong to the view, so this is a new MVC problem that my design added.
3. There is still no real model class. The list of cars is created in `CarApplication` and handed to `CarController`, `TimeLoop` and `DrawPanel`. 
4. The view can change the model. `DrawPanel` gets the real Car objects. It only reads them, but nothing stops it from calling `gas()` or `setPosition()`.