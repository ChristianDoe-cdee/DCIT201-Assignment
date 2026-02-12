public class GradeReport {
    /**
     * Validates if a score is between 0 and 100 inclusive.
     * @param score the score to validate
     * @return true if valid, false otherwise
     */
    public static boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    /**
     * Converts a numeric score to a letter grade.
     * A: 90-100, B: 80-89, C: 70-79, D: 60-69, F: below 60.
     * @param score the numeric score
     * @return the letter grade as a char
     */
    public static char letterGrade(double score) {
        if (score >= 90) return 'A';
        if (score >= 80) return 'B';
        if (score >= 70) return 'C';
        if (score >= 60) return 'D';
        return 'F';
    }

    /**
     * Overloaded method: calculates average of two scores.
     * Validates each score, computes average, gets letter grade, prints performance message.
     * @param score1 first score
     * @param score2 second score
     */
    public static void calculateClassAverage(double score1, double score2) {
        executeGradeReport(score1, score2);
    }

    /**
     * Overloaded method: calculates average of array of scores.
     * Validates each score, computes average, gets letter grade, prints performance message.
     * @param scores array of scores
     */
    public static void calculateClassAverage(double[] scores) {
        executeGradeReport(scores);
    }

    /**
     * Private helper: core logic for grade reporting.
     * Prints "Invalid score" if any invalid, else average, letter grade, and message.
     */
    private static void executeGradeReport(double... scores) {
        double sum = 0;
        for (double score : scores) {
            if (!validateScore(score)) {
                System.out.println("Invalid score");
                return;
            }
            sum += score;
        }
        double average = sum / scores.length;
        char grade = letterGrade(average);
        System.out.printf("Average: %.2f, Grade: %c, Performance: %s%n", average, grade,
                (grade == 'A' || grade == 'B') ? "Excellent" :
                (grade == 'C') ? "Good" :
                (grade == 'D') ? "Needs Improvement" : "Failing");
    }

    // Demo usage
    public static void main(String[] args) {
        System.out.println("Version 1: Two scores");
        calculateClassAverage(85.0, 92.0);  // Average: 88.50, Grade: B, Performance: Excellent

        System.out.println("\nVersion 2: Array of scores");
        calculateClassAverage(new double[]{85.0, 92.0, 78.0});  // Average: 85.00, Grade: B, Performance: Excellent

        System.out.println("\nInvalid score example");
        calculateClassAverage(85.0, 105.0);  // Invalid score
    }
}
