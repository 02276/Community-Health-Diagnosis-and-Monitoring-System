public class Symptoms {

    boolean fever;
    boolean headache;
    boolean vomiting;
    boolean weakness;
    boolean chills;
    boolean diarrhea;
    boolean cough;
    boolean soreThroat;
    boolean lossOfTaste;

    public Symptoms(boolean fever, boolean headache, boolean vomiting,
                    boolean weakness, boolean chills,
                    boolean diarrhea, boolean cough,
                    boolean soreThroat, boolean lossOfTaste) {

        this.fever = fever;
        this.headache = headache;
        this.vomiting = vomiting;
        this.weakness = weakness;
        this.chills = chills;
        this.diarrhea = diarrhea;
        this.cough = cough;
        this.soreThroat = soreThroat;
        this.lossOfTaste = lossOfTaste;
    }

    public static void main(String[] args) {

        // Create a Symptoms object (example case)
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

        // Display symptoms
        System.out.println("Patient Symptoms:");
        System.out.println("-------------------");
        System.out.println("Fever: " + s.fever);
        System.out.println("Headache: " + s.headache);
        System.out.println("Vomiting: " + s.vomiting);
        System.out.println("Weakness: " + s.weakness);
        System.out.println("Chills: " + s.chills);
        System.out.println("Diarrhea: " + s.diarrhea);
        System.out.println("Cough: " + s.cough);
        System.out.println("Sore Throat: " + s.soreThroat);
        System.out.println("Loss of Taste: " + s.lossOfTaste);
    }
}