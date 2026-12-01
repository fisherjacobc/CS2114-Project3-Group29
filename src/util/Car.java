package util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents a car with a FIFO passenger queue.
 * 
 * @author Aishwarya Shah aishwaryashah28
 * @version 10 Nov 2026
 */
public class Car {
    public static final int MIN_STOP_MINUTES = 2;
    public static final int MAX_STOP_MINUTES = 5;

    private int carId;
    private Queue<Passenger> passengerQueue;
    private int capacity;
    private int minutesUntilNextStop;
    private Random random;

    /**
     * Creates an empty car.
     *
     * @param carId the car's ID
     * @param capacity the maximum number of passengers
     * @throws IllegalArgumentException if either number is below 1
     */
    public Car(int carId, int capacity) {
        if (carId < 1 || capacity < 1) {
            throw new IllegalArgumentException(
                "Car ID and capacity must both be at least 1.");
        }

        this.carId = carId;
        this.capacity = capacity;
        passengerQueue = new Queue<>();
        random = new Random();
        minutesUntilNextStop = 0;
    }

    /**
     * Returns the car's ID.
     *
     * @return the ID
     */
    public int getCarId() {
        return carId;
    }

    /**
     * Returns the maximum number of passengers.
     *
     * @return the capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns the passenger queue.
     * Use loadPassenger and dropOffPassenger to change passengers
     * so the timer stays correct.
     *
     * @return the passenger queue
     */
    public Queue<Passenger> getPassengerQueue() {
        return passengerQueue;
    }

    /**
     * Adds a passenger if a seat is available.
     *
     * @param passenger the passenger to add
     * @return true if added, or false if null or full
     */
    public boolean loadPassenger(Passenger passenger) {
        if (passenger == null || isFull()) {
            return false;
        }

        boolean wasEmpty = isEmpty();
        passengerQueue.enqueue(passenger);

        if (wasEmpty) {
            startNextStop();
        }

        return true;
    }

    /**
     * Removes the passenger who entered first and updates the timer.
     *
     * @return the removed passenger, or null if empty
     */
    public Passenger dropOffPassenger() {
        if (isEmpty()) {
            return null;
        }

        Passenger passenger = passengerQueue.dequeue();
        startNextStop();
        return passenger;
    }

    /**
     * Starts a timer for the next passenger, or clears it
     * when the car is empty.
     */
    private void startNextStop() {
        if (isEmpty()) {
            minutesUntilNextStop = 0;
        }
        else {
            minutesUntilNextStop = MIN_STOP_MINUTES
                + random.nextInt(
                    MAX_STOP_MINUTES - MIN_STOP_MINUTES + 1);
        }
    }

    /**
     * Returns the time remaining until the next stop.
     *
     * @return remaining minutes, or zero if empty
     */
    public int getMinutesUntilNextStop() {
        return minutesUntilNextStop;
    }

    /**
     * Advances this car and drops off passengers as stops are reached.
     * Leftover time is applied to the next stop.
     *
     * @param minutesElapsed the minutes to advance
     * @return passengers dropped off during this time, in FIFO order
     * @throws IllegalArgumentException if minutes are negative
     */
    public List<Passenger> advanceTime(int minutesElapsed) {
        if (minutesElapsed < 0) {
            throw new IllegalArgumentException(
                "Elapsed minutes cannot be negative.");
        }

        List<Passenger> droppedOff = new ArrayList<>();
        int remainingTime = minutesElapsed;

        while (!isEmpty()
            && remainingTime >= minutesUntilNextStop) {
            remainingTime -= minutesUntilNextStop;
            droppedOff.add(dropOffPassenger());
        }

        if (!isEmpty()) {
            minutesUntilNextStop -= remainingTime;
        }

        return droppedOff;
    }

    /**
     * Checks whether all seats are occupied.
     *
     * @return true if full
     */
    public boolean isFull() {
        return passengerQueue.size() >= capacity;
    }

    /**
     * Checks whether the car has no passengers.
     *
     * @return true if empty
     */
    public boolean isEmpty() {
        return passengerQueue.isEmpty();
    }

    /**
     * Returns the next passenger's destination.
     *
     * @return the next destination, or null if empty
     */
    public String getDestination() {
        if (isEmpty()) {
            return null;
        }

        return passengerQueue.peek().getDestination();
    }

    /**
     * Returns a separate list of passengers in drop-off order.
     *
     * @return a passenger list, or an empty list
     */
    public List<Passenger> getPassengers() {
        if (isEmpty()) {
            return new ArrayList<>();
        }

        return new ArrayList<>(passengerQueue.toList());
    }
}