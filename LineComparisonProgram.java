import java.util.Scanner;

class Line implements Comparable<Line> {
    double x1, y1, x2, y2;

    // Constructor
    Line(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    // Method to calculate length
    double length() {
        return Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
    }

    // UC 2: Override equals() to check line equality
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Line)) return false;
        Line other = (Line) obj;

        return Double.compare(this.length(), other.length()) == 0;
    }

    // UC 3: CompareTo to compare line lengths
    @Override
    public int compareTo(Line other) {
        return Double.compare(this.length(), other.length());
    }
}

public class LineComparisonProgram {
    public static void main(String[] args) {

        System.out.println("Welcome to Line");
        System.out.println("Comparison Computation");
        System.out.println("Program on Master Branch\n");
        System.out.println("START\n");

        Scanner sc = new Scanner(System.in);

        // UC 1: Input first line
        System.out.println("Enter Line 1 points (x1 y1 x2 y2):");
        Line line1 = new Line(sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.println("Length of Line 1 = " + line1.length());

        // Input second line
        System.out.println("\nEnter Line 2 points (x1 y1 x2 y2):");
        Line line2 = new Line(sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.println("Length of Line 2 = " + line2.length());

        // UC 2: Check equality
        System.out.println("\nUC 2: Checking Equality Using equals()");
        if (line1.equals(line2)) {
            System.out.println("Both lines are EQUAL.");
        } else {
            System.out.println("Both lines are NOT equal.");
        }

        // UC 3: Compare two lines
        System.out.println("\nUC 3: Comparing Using compareTo()");
        int result = line1.compareTo(line2);

        if (result == 0) {
            System.out.println("Line 1 and Line 2 are EQUAL in length.");
        } else if (result > 0) {
            System.out.println("Line 1 is GREATER than Line 2.");
        } else {
            System.out.println("Line 1 is LESS than Line 2.");
        }

        sc.close();
    }
}
