public class ProductRating {
    public static void main(String[] args) {
        // Step 1: Initialize 2D array with given ratings
        int[][] ratings = {
            {4, 5, 4},
            {3, 5, 3},
            {4, 5, 3},
            {1, 2, 1}
        };

        int customers = ratings.length;      // 4
        int criteria = ratings[0].length;    // 3

        // Step 2: Calculate average for each criterion (Product, Packaging, Delivery)
        double[] avgCriterion = new double[criteria];

        for (int j = 0; j < criteria; j++) {
            int sum = 0;
            for (int i = 0; i < customers; i++) {
                sum += ratings[i][j];
            }
            avgCriterion[j] = (double) sum / customers;
        }

        // Step 3: Display header and averages per criterion
        System.out.printf("%-10s %-8s %-8s %-8s%n", "Rating", "Product", "Package", "Delivery");
        System.out.printf("%-10s", "Average");
        for (int j = 0; j < criteria; j++) {
            System.out.printf("%-8.2f", avgCriterion[j]);
        }
        System.out.println("\n");

        // Step 4: Display each customer's average rating
        for (int i = 0; i < customers; i++) {
            int sum = 0;
            for (int j = 0; j < criteria; j++) {
                sum += ratings[i][j];
            }
            double avg = (double) sum / criteria;
            System.out.printf("Customer %d provides the average rating %.2f%n", i + 1, avg);
        }
    }
}