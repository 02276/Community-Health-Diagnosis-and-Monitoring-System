public class Prevention {

    public static String getAdvice(String disease) {

        switch (disease) {

            case "Malaria":
                return "Use mosquito nets and avoid stagnant water.";

            case "Typhoid":
                return "Drink clean water and maintain hygiene.";

            case "Cholera":
                return "Drink safe water and wash hands regularly.";

            case "Flu":
                return "Rest, drink fluids, and avoid close contact.";

            case "COVID-19":
                return "Wear masks, wash hands, and maintain distance.";

            default:
                return "Please visit a hospital for proper medical advice.";
        }
    }

    public static void main(String[] args) {

        String disease = "Malaria";

        String advice = getAdvice(disease);

        System.out.println("Disease: " + disease);
        System.out.println("Prevention Advice: " + advice);
    }
}