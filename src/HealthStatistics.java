import java.util.HashMap;

public class HealthStatistics {

    private static HashMap<String, Integer> diseaseCount = new HashMap<>();

    // Record a disease occurrence
    public static void recordDisease(String disease) {
        diseaseCount.put(disease, diseaseCount.getOrDefault(disease, 0) + 1);
    }

    // Get all statistics
    public static String getStats() {
        StringBuilder stats = new StringBuilder();

        for (String disease : diseaseCount.keySet()) {
            stats.append(disease)
                    .append(": ")
                    .append(diseaseCount.get(disease))
                    .append("\n");
        }

        return stats.toString();
    }

    // Get the most common disease
    public static String mostCommonDisease() {
        String top = "None";
        int max = 0;

        for (String disease : diseaseCount.keySet()) {
            int count = diseaseCount.get(disease);

            if (count > max) {
                max = count;
                top = disease;
            }
        }

        return top;
    }

    // -------------------------------
    // MAIN METHOD FOR TESTING
    // -------------------------------
    public static void main(String[] args) {

        // Record some sample diseases
        recordDisease("Malaria");
        recordDisease("Malaria");
        recordDisease("Typhoid");
        recordDisease("Flu");
        recordDisease("Malaria");

        // Display statistics
        System.out.println("Health Statistics:");
        System.out.println("------------------");
        System.out.println(getStats());

        // Display the most common disease
        System.out.println("Most Common Disease: " + mostCommonDisease());
    }
}