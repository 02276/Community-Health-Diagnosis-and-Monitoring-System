public class DiagnosisEngine {

    public static String diagnose(Symptoms s) {

        int malaria = 0;
        int typhoid = 0;
        int cholera = 0;
        int flu = 0;
        int covid = 0;

        // Malaria
        if (s.fever) malaria++;
        if (s.headache) malaria++;
        if (s.chills) malaria++;

        // Typhoid
        if (s.fever) typhoid++;
        if (s.vomiting) typhoid++;
        if (s.weakness) typhoid++;

        // Cholera
        if (s.diarrhea) cholera++;
        if (s.vomiting) cholera++;
        if (s.weakness) cholera++;

        // Flu
        if (s.fever) flu++;
        if (s.cough) flu++;
        if (s.soreThroat) flu++;

        // COVID-19
        if (s.fever) covid++;
        if (s.cough) covid++;
        if (s.lossOfTaste) covid++;

        if (malaria >= 2) return "Malaria";
        if (typhoid >= 2) return "Typhoid";
        if (cholera >= 2) return "Cholera";
        if (flu >= 2) return "Flu";
        if (covid >= 2) return "COVID-19";

        return "Unknown";
    }

    public static void main(String[] args) {

        // Create a sample Symptoms object
        Symptoms s = new Symptoms(
                true,   // fever
                true,   // headache
                false,  // vomiting
                true,   // weakness
                true,   // chills
                false,  // diarrhea
                false,  // cough
                false,  // sore throat
                false   // loss of taste
        );

        // Call diagnose method
        String result = diagnose(s);

        // Print result
        System.out.println("Diagnosis Result:");
        System.out.println("------------------");
        System.out.println(result);
    }
}