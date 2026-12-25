// 660610808 Kamonsak Maneewong

public class HealthRecord {
    // Instance field
    private int height; // person's height in centimeters

    // Constants (static final)
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Class-level tracking (static)
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;         // count number of objects
    private static double averageHeight = 0.0; // track average height

    // Constructor: set height first so counter acts as 'n' in the formula, then increment counter
    public HealthRecord(int height) {
        setHeight(height);
        counter++;
    }

    // Getter for instance height
    public int getHeight() {
        return this.height;
    }

    // Setter with validation, min/max tracking, and running average calculation
    public void setHeight(int height) {
        // Validate height is within permitted range (30 - 275 cm)
        if (height >= MIN_PERMITTED_HEIGHT && height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;

            // Update tallest and shortest heights only when a valid height is set
            if (this.height > tallestHeight) {
                tallestHeight = this.height;
            }
            if (this.height < shortestHeight) {
                shortestHeight = this.height;
            }
        } else {
            // Invalid height is replaced with DEFAULT_HEIGHT
            this.height = DEFAULT_HEIGHT;
        }

        // Update average height using validated this.height: y' = (y * n + x) / (n + 1)
        if (counter == 0) {
            // Handle the first student case
            averageHeight = this.height;
        } else {
            averageHeight = (averageHeight * counter + this.height) / (counter + 1);
        }
    }

    // Static getters
    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    public static int getCounter() {
        return counter;
    }

    // Instance method to get individual details
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Static method to return class-level statistics as a formatted String
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                String.format("The average height (cm): %.2f", getAverageHeight());
    }

    // Static method to display class-level statistics directly
    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }
}