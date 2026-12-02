public class GradeProcessor {

    static double average(int m1, int m2, int m3,
                          double w1, double w2, double w3) {

        return (m1 * w1 + m2 * w2 + m3 * w3)
                / (w1 + w2 + w3);
    }

    static String grade(double avg) {
        return avg >= 90 ? "A" :
               avg >= 75 ? "B" :
               avg >= 60 ? "C" : "F";
    }

    static boolean pass(int m1, int m2, int m3, double avg) {

        int count = (m1 >= 35 ? 1 : 0)
                  + (m2 >= 35 ? 1 : 0)
                  + (m3 >= 35 ? 1 : 0);

        return avg >= 40 && count >= 2;
    }

    public static void main(String[] args) {

        int[][] marks = {
            {90, 85, 95},
            {70, 80, 75},
            {40, 35, 50},
            {20, 20, 100}
        };

        double w1 = 0.3;
        double w2 = 0.3;
        double w3 = 0.4;

        for (int i = 0; i < marks.length; i++) {

            double avg = average(
                marks[i][0],
                marks[i][1],
                marks[i][2],
                w1, w2, w3
            );

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Average: " + avg);
            System.out.println("Grade: " + grade(avg));
            System.out.println("Pass: " +
                pass(marks[i][0], marks[i][1], marks[i][2], avg));
        }
    }
}