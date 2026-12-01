package rideshare;

import java.util.ArrayList;
import java.util.List;
import util.Car;
import util.Passenger;

/**
 * <h3>RoadmapView</h3>
 *
 * Builds the roadmap screen
 *
 * @author fisherjc
 * @version 1 Dec 2026
 */
public class RoadmapView {
    public static final int maxRouteWidth = 48;
    public static final int maxColsPerMin = 4;
    public static final double avgStopMinutes =
        (Car.MIN_STOP_MINUTES + Car.MAX_STOP_MINUTES) / 2.0;

    private static final char carSymbol = '▶';
    private static final char roadLine = '-';
    private static final char estimatedRoadLine = '.';
    private static final char stopSymbol = '●';

    /**
     * Builds the roadmap lines for every car
     *
     * @param cars
     *            the cars to show
     * @param elapsedMinutes
     *            the total simulated time
     * @return the lines to print, in order
     */
    public List<String> buildRoadmap(List<Car> cars, long elapsedMinutes) {
        List<String> lines = new ArrayList<>();
        lines.add("Clock: " + elapsedMinutes + " minute(s) elapsed.");

        if (cars.isEmpty()) {
            lines.add("");
            lines.add("No cars.");
            return lines;
        }

        double columnsPerMinute = columnsPerMinute(cars);
        lines.add(String.format("Scale: each %c is about %s of a minute",
            roadLine, "1/" + (int) columnsPerMinute));
        lines.add(estimatedRoadLine + " is an estimate: each stop takes "
            + Car.MIN_STOP_MINUTES + "-" + Car.MAX_STOP_MINUTES + " min");

        for (Car car : cars) {
            lines.add("");
            addCarLines(lines, car, columnsPerMinute);
        }

        return lines;
    }


    /**
     * Builds the route line for a car's route. The road to the first stop
     * is solid and scaled by its minutes, and the road to each later stop is
     * dotted and scaled by avgStopMinutes.
     *
     * @param minutesToFirstStop
     *            the minutes left until the first stop
     * @param stopCount
     *            the number of stops, or 0 for an empty car
     * @param columnsPerMinute
     *            how many columns one minute takes
     * @return the route line
     */
    public String buildRouteLine(
        int minutesToFirstStop,
        int stopCount,
        double columnsPerMinute) {
        if (stopCount == 0) {
            return carSymbol + " (no stops)";
        }

        StringBuilder route = new StringBuilder();
        route.append(carSymbol);

        double totalMinutes = 0;
        int position = 0;


        for (int stop = 1; stop <= stopCount; stop++) {
            boolean known = stop == 1;
            totalMinutes += known ? minutesToFirstStop : avgStopMinutes;
            int next = Math.max(
                (int)Math.round(totalMinutes * columnsPerMinute),
                position + 2);

            char road = known ? roadLine : estimatedRoadLine;
            route.append(String.valueOf(road).repeat(next - position - 1));
            route.append(stopMarker(stop));
            position = next;
        }

        return route.toString();
    }


    /**
     * Returns when a stop is expected. The first stop's time is known, so
     * it's exact. Each later stop adds MIN_STOP_MINUTES to MAX_STOP_MINUTES,
     * so it's shown as a range.
     *
     * @param minutesToFirstStop
     *            the minutes left until the first stop
     * @param stopNumber
     *            the stop's position, starting at 1
     * @return the arrival time, such as "3 min" or "5-8 min"
     */
    public String arrivalEstimate(int minutesToFirstStop, int stopNumber) {
        if (stopNumber == 1) {
            return minutesToFirstStop + " min";
        }

        int laterStops = stopNumber - 1;
        return (minutesToFirstStop + laterStops * Car.MIN_STOP_MINUTES) + "-"
            + (minutesToFirstStop + laterStops * Car.MAX_STOP_MINUTES)
            + " min";
    }


    /**
     * Picks a scale so the longest route fits in cols.
     *
     * @param cars
     *            the cars being shown
     * @return the number of columns one minute takes
     */
    private double columnsPerMinute(List<Car> cars) {
        double longest = 0;
        for (Car car : cars) {
            int stops = car.getPassengers().size();
            if (stops > 0) {
                longest = Math.max(longest, car.getMinutesUntilNextStop()
                    + (stops - 1) * avgStopMinutes);
            }
        }

        if (longest == 0) {
            return maxColsPerMin;
        }

        return Math.min(maxColsPerMin,
            maxRouteWidth / longest);
    }


    /**
     * Adds a car's heading, route line, and one line per stop
     *
     * @param lines
     *            the lines to add to
     * @param car
     *            the car to show
     * @param columnsPerMinute
     *            how many columns one minute takes
     */
    private void addCarLines(
        List<String> lines,
        Car car,
        double columnsPerMinute) {
        List<Passenger> passengers = car.getPassengers();
        int minutesToFirstStop = car.getMinutesUntilNextStop();

        lines.add("Car " + car.getCarId() + " (" + passengers.size() + "/"
            + car.getCapacity() + ")");
        lines.add("  " + buildRouteLine(minutesToFirstStop, passengers.size(),
            columnsPerMinute));

        for (int stop = 1; stop <= passengers.size(); stop++) {
            Passenger passenger = passengers.get(stop - 1);
            lines.add("  " + stopMarker(stop) + " " + passenger.getName()
                + " => " + passenger.getDestination() + " (arrives in "
                + arrivalEstimate(minutesToFirstStop, stop) + ")");
        }
    }


    /**
     * Returns the marker for a stop
     *
     * @param stopNumber
     *            the stop's position, starting at 1
     * @return the marker
     */
    private char stopMarker(int stopNumber) {
        if (stopNumber <= 9) {
            return (char)('0' + stopNumber);
        }

        return stopSymbol;
    }
}
