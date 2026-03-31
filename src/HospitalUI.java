import javax.swing.*;
import java.awt.*;

public class HospitalUI extends JFrame {

    JTextField nameField;
    JComboBox<String> genderBox;
    JTextField ageField;

    JCheckBox feverBox, headacheBox, vomitingBox, weaknessBox, chillsBox;
    JCheckBox diarrheaBox, coughBox, soreThroatBox, lossOfTasteBox;

    JTextArea resultArea;

    public HospitalUI() {
        UIManager.put("Label.foreground", Color.BLACK);

        setTitle("Community Health System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

// Set background image
        setContentPane(new BackgroundPanel("hospital.jpg"));

        setLayout(new BorderLayout());

// Optional (only if NOT using image)
// getContentPane().setBackground(new Color(230, 245, 255));

        JLabel title = new JLabel("Community Health Diagnosis System", JLabel.CENTER);
        title.setForeground(new Color(0, 102, 153));
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.setBackground(new Color(255, 255, 255, 180));
        centerPanel.setOpaque(true);


        // PATIENT PANEL
        JPanel patientPanel = new JPanel(new GridLayout(3, 2));
        patientPanel.setBackground(new Color(255, 255, 255, 180));
        patientPanel.setOpaque(true);
        patientPanel.setBorder(BorderFactory.createTitledBorder("Patient Info"));


        ageField = new JTextField();

        String[] genders = {"Male", "Female"};
        genderBox = new JComboBox<>(genders);

        nameField = new JTextField();
        patientPanel.add(new JLabel("Patient Name:"));
        patientPanel.add(nameField);
        patientPanel.add(new JLabel("Age:"));
        patientPanel.add(ageField);
        patientPanel.add(new JLabel("Gender:"));
        patientPanel.add(genderBox);

        // SYMPTOMS PANEL
        JPanel symptomsPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        symptomsPanel.setBackground(new Color(255, 255, 255, 180));
        symptomsPanel.setOpaque(true);
        symptomsPanel.setBackground(new Color(240, 255, 240));
        symptomsPanel.setBorder(BorderFactory.createTitledBorder("Symptoms"));

        feverBox = new JCheckBox("Fever");
        headacheBox = new JCheckBox("Headache");
        vomitingBox = new JCheckBox("Vomiting");
        weaknessBox = new JCheckBox("Weakness");
        chillsBox = new JCheckBox("Chills");
        diarrheaBox = new JCheckBox("Diarrhea");
        coughBox = new JCheckBox("Cough");
        soreThroatBox = new JCheckBox("Sore Throat");
        lossOfTasteBox = new JCheckBox("Loss of Taste");

        symptomsPanel.add(feverBox);
        symptomsPanel.add(headacheBox);
        symptomsPanel.add(vomitingBox);
        symptomsPanel.add(weaknessBox);
        symptomsPanel.add(chillsBox);
        symptomsPanel.add(diarrheaBox);
        symptomsPanel.add(coughBox);
        symptomsPanel.add(soreThroatBox);
        symptomsPanel.add(lossOfTasteBox);

        centerPanel.add(patientPanel);
        centerPanel.add(symptomsPanel);

        add(centerPanel, BorderLayout.CENTER);

        // BUTTONS
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(255, 255, 255, 120));
        buttonPanel.setOpaque(true);
        JButton diagnoseBtn = new JButton("Diagnose");
        JButton statsBtn = new JButton("Show Statistics");
        diagnoseBtn.setBackground(new Color(0, 153, 76));
        diagnoseBtn.setForeground(Color.WHITE);

        statsBtn.setBackground(new Color(0, 102, 204));
        statsBtn.setForeground(Color.WHITE);

        buttonPanel.add(diagnoseBtn);
        buttonPanel.add(statsBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // RESULT AREA
        resultArea = new JTextArea(10, 30);
        resultArea.setBackground(new Color(255, 255, 200));
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        resultArea.setEditable(false);
        resultArea.setBorder(BorderFactory.createTitledBorder("Results"));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setPreferredSize(new Dimension(250, 0)); // adjust width here

        add(scrollPane, BorderLayout.EAST);

        // DIAGNOSE
        diagnoseBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter patient name!");
                    return;
                }
                int age = Integer.parseInt(ageField.getText());
                String gender = (String) genderBox.getSelectedItem();

                Patient patient = new Patient(name, age, gender);

                Symptoms s = new Symptoms(
                        feverBox.isSelected(),
                        headacheBox.isSelected(),
                        vomitingBox.isSelected(),
                        weaknessBox.isSelected(),
                        chillsBox.isSelected(),
                        diarrheaBox.isSelected(),
                        coughBox.isSelected(),
                        soreThroatBox.isSelected(),
                        lossOfTasteBox.isSelected()
                );

                String disease = DiagnosisEngine.diagnose(s);
                HealthStatistics.recordDisease(disease);

                resultArea.setText(
                        "Patient: " + name +
                                "\nDisease: " + disease +
                                "\n\nPrevention:\n" +
                                Prevention.getAdvice(disease) +
                                "\n\nDisclaimer: Not a medical diagnosis."
                );

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid age!");
            }
        });

        // STATISTICS
        statsBtn.addActionListener(e -> {
            String stats = HealthStatistics.getStats();
            String common = HealthStatistics.mostCommonDisease();

            resultArea.setText(
                    "--- Statistics ---\n" +
                            stats +
                            "\nMost Common Disease: " + common
            );
        });
    }
}
