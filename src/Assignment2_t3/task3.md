## Task 3 – More Design Patterns

Our group divided the assignment between us and worked on Tasks 1, 2, 4 and 5 first. Task 3 was written afterwards, which means that some of the design improvements discussed here had already been implemented by the time we reviewed the design patterns - Waldean

### Changes already made in Tasks 4 and 5

As part of implementing the design changes from Task 2, we made several improvements to the original design:

- Added `TimeLoop` to handle the timing of the game separately.
- Introduced the `Turbo` interface to make it easier to add different types of cars with turbo functionality.
- Moved image handling into `DrawPanel`, separating drawing responsibilities from other parts of the code.
- Added `CarControlListener` to handle user input.
- Added buttons to create and remove cars.
- Introduced a `CarFactory` to separate car creation from the rest of the program.

### Observer Pattern

When reviewing our design, I identified that we could improve the use of the Observer pattern by moving more of the functionality into `CarModel`.

The idea is to let `CarModel` handle more of the changes related to the cars and notify other parts of the program when something changes. This would reduce the amount of responsibility placed on other classes and avoid having them communicate directly with each other unnecessarily.

I think this would make the code easier to maintain because each class would have a clearer responsibility. It would also make it easier to add new functionality without having to change several different classes.

**Implementation status:** This was identified as a possible improvement in Task 3, with the intention of moving more functionality into `CarModel` to reduce the responsibilities of other classes.

### Factory Method Pattern

We had already introduced a simple factory in our earlier implementation. However, I developed this further by creating a `CarFactory` interface with three different implementations: `VolvoFactory`, `SaabFactory` and `RandomCarFactory`.

Each factory implements the same interface but creates cars in a different way. For example, `VolvoFactory` creates Volvo cars, while `SaabFactory` creates Saab cars. `RandomCarFactory` can create different types of cars randomly.

This is an example of the Factory Method pattern because the creation of car objects is handled by separate factory classes rather than being handled directly by the main program.

This makes the code easier to extend because we can add more factory implementations in the future without having to change the code that uses them. It also keeps the car creation logic separate from the rest of the program.

**Implementation status:** Implemented. We extended the original simple factory into an interface with separate factory classes.

### Bridge Pattern

We considered using the Bridge pattern but decided not to implement it.

The Bridge pattern could help separate different parts of the design so that they can be changed independently. However, we felt that this would add unnecessary complexity to our current project.

Since the program does not currently have a need for that level of separation, we decided that keeping the existing design simpler was the better choice. In our opinion, introducing the Bridge pattern would make the code harder to understand without providing enough benefit.

**Implementation status:** Not implemented. We decided that the additional abstraction was not necessary for the current requirements of the project.