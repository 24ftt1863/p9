import java.util.Scanner;
public class GradeMCQ {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 2D array for students' answers
        char[][] answers = {
            {'A', 'B', 'A', 'C', 'C', 'D'},
            {'D', 'B', 'A', 'B', 'C', 'A'},
            {'A', 'B', 'D', 'C', 'C', 'A'},
            {'C', 'B', 'A', 'A', 'B', 'C'}
        };

        // Create a 1D array for the key
        char[] key = new char[6];

        // Get key input from lecturer
        System.out.println("Enter the key to the MCQ:");
        for (int i = 0; i < key.length; i++) {
            key[i] = input.next().toUpperCase().charAt(0);
        }

        System.out.println();

        // Compare each student's answers with the key
        for (int i = 0; i < answers.length; i++) {
            int correctCount = 0;

            for (int j = 0; j < answers[i].length; j++) {
                if (answers[i][j] == key[j]) {
                    correctCount++;
                }
            }

            // Determine pass or fail
            String result = (correctCount >= 3) ? "passed" : "failed";

            // Display result
            System.out.println("Student " + i + "'s correct count is " + correctCount 
                + ". Therefore, he/she " + result + " the test.");
        }
    }
}