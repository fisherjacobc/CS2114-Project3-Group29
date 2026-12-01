# Queue Ride
## Virginia Tech | CS2114 | Project 3 | Group 29
### Members

- Jacob Fisher ([@fisherjacobc](https://github.com/fisherjacobc))
- Aishwarya Shah ([@aishwaryashah28](https://github.com/aishwaryashah28))

## Overview
Queue Ride is an interactive, console-based queue system written in Java that simulates a car rideshare service, similar to Uber. Users can be prompted to enter their name and destination to request a ride. Once they enter the car, the first person who entered will be the first one dropped off. The second person is be dropped off next, and so on. Users can also be able to see who is in the car and who will be dropped off next.

## How to Compile & Run
Open up VS Code with the Java Language Support Extension Pack, and head to [`Main.java`](/src/rideshare/Main.java). From there, you can click on 'Run' and go through the simulation.

VS Code will automatically compile for you, but if you wish to compile manually, you can use `javac **/*.java`.

To run tests, head to the Testing tab (looks like a beaker icon), and you can run the full suite of tests all at once and get a code coverage report.

## Three-Minute Demo

**0:00–0:20 — Introduce the project**

Open `src/rideshare/Main.java` and click Run. Press Enter whenever the program pauses after displaying a message.

**0:20–0:40 — Create the cars**

- Enter `1` to initialize cars.
- Enter `2` for the number of cars.
- Enter `1` for the capacity of each car.

**0:40–1:10 — Add three passengers**

- Enter `2`, then enter `Maya` and `Library`.
- Enter `2` again, then enter `Sam` and `Gym`.
- Enter `2` again, then enter `Alex` and `Dining Hall`.
- Enter `5` to display the passengers.

**1:10–1:40 — Assign passengers and show a full system**

- Enter `3` to assign Maya to car 1.
- Enter `3` again to assign Sam to car 2.
- Enter `3` again to try assigning Alex.
- Enter `5` to show the passengers.

**1:40–2:05 — Drop off a passenger and reuse the seat**

- Enter `4`, then enter `1` for the car ID.
- Enter `3` to assign Alex to the available seat.
- Enter `5` to display the updated passengers.

**2:05–2:30 — Demonstrate invalid input**

- Enter `4`, then enter `99` for a car that does not exist.
- Enter `2`, enter only spaces for the passenger name, and enter `Library` as the destination.

**2:30–2:50 — Show the tests**

Switch to the VS Code Testing panel and run `RideshareModelTest` and `RideshareControllerTest`.

Show the actual test results.

**2:50–3:00 — Finish**

Return to the program and enter `0` to quit.

## Attribution + GenAI Note
### Attribution
#### Deliverable 3
| File | Attribution |
| ---- | ----------- |
| rideshare.Main | Jacob (Wrote/Reviewed) |
| rideshare.RideshareController | Jacob (Wrote/Reviewed) |
| rideshare.RideshareModel | Aishwarya/GenAI (Wrote), Aishwarya (Reviewed) |
| rideshare.RideshareView | Jacob (Wrote/Reviewed) |
| util.Car | Aishwarya (Wrote/Reviewed) |
| util.CarTest | Jacob (Wrote/Tested) |
| util.Node | Jacob (Wrote/Reviewed) |
| util.NodeTest | Jacob (Wrote/Reviewed) |
| util.Passenger | Aishwarya (Wrote/Reviewed) |
| util.PassengerTest | Jacob (Wrote/Tested) |
| util.Queue | Jacob (Wrote/Reviewed) |
| util.QueueTest | Jacob (Wrote/Reviewed) |

#### Deliverable 4
| File | Attribution |
| ---- | ----------- |
| rideshare.RideshareModel | Aishwarya added the dropped-off passenger history and a method for retrieving it. |
| rideshare.RideshareModelTest | Aishwarya added tests for model operations, invalid input, and dropped-off passenger history. |
| rideshare.RideshareController | Jacob added/updated methods for handling time simulations and dropoffs. |
| rideshare.RideshareControllerTest | Aishwarya added controller tests and a test view that supplies input and records messages. |
| rideshare.RideshareView | Jacob revamped the view to look cleaner. |
| README.md | Jacob updated the main README content. Aishwarya drafted Deliverable 4 attribution. |

#### Deliverable 5
| File | Attribution |
| ---- | ----------- |
| util.Car | Aishwarya updated the class to support countdowns and automatic passenger drop offs. |
| rideshare.RideshareModel | Aishwarya updated the model to advance all cars and record automatic drop offs. |
| util.CarTest | Aishwarya added tests for the countdown, automatic drop-offs, and invalid time input. |
| rideshare.RideshareModelTest | Aishwarya added tests with GenAI assistance and reviewed and edited them before use. |
| rideshare.RideshareController | Jacob connected the RideshareController to the RoadmapView. |
| rideshare.RideshareControllerTest | Jacob added some tests that coorespond with linking the RideshareController and the RoadmapView. |
| rideshare.RideshareView | Jacob consolidated the box methods and streamlined them. |
| rideshare.RoadmapView | Jacob implemented the roadmap view functionalities. |
| README.md | Aishwarya and Jacob worked on updating the README content for the final deliverable. |


### GenAI
#### Deliverable 3
GenAI was used in part for the initial programming of the `RideshareModel` class. The output was modified and thoroughly reviewed by Aishwarya.
#### Deliverable 4
Aishwarya used GenAI to help write the `RideshareModelTest` and `RideshareControllerTest` classes, including tests for normal behavior and invalid input. Before using the code, Aishwarya thoroughly reviewed it and made changes as needed to make sure it matched the project.
#### Deliverable 5
Aishwarya used GenAI to help write tests for the RideshareModelTest class for clock driven drop offs, drop off history, and invalid time input. Before using the tests, Aishwarya thoroughly reviewed and edited the tests to make sure they matched the project.
