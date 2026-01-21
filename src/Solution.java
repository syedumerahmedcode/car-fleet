import java.util.Arrays;

public class Solution {

    public int carFleet(int target, int[] position, int[] speed) {
        /**
         * Solving this problem using 2D array
         */
        int n = position.length;
        /**
         * This contains car position and time
         */
        double[][] cars = new double[n][2];
        /**
         * filling up the car array
         */
        for (int i = 0; i < n; i++) {
            /**
             * Storing car position
             */
            cars[i][0] = position[i];
            /**
             * Storing the result of the formula:
             * distance/speed
             * This give us the time to reach the destination.
             */
            cars[i][1] = (double) (target - position[i]) / speed[i];
        }
        /**
         * Sorting the cars based on the current position of the given cars
         */
        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));

        int count = 0;
        /**
         * what was the previous time for the car to reach to the end
         */
        double prevTime = 0;
        for (double[] car : cars) {
            /**
             * If time of car i.e. car[1] > previous time of the car in the sorted array,
             * they become one fleet
             */
            if (car[1] > prevTime) {
                count++;
                /**
                 * Update the prevTime of the last car that just came in so that it is factored
                 * in next calculation
                 */
                prevTime = car[1];
            }
        }
        return count;
    }
}
