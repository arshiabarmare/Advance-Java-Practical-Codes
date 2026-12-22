//Contain Q2 and Q3 code.
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Q2_3 extends JFrame
{
    JTextField idField, nameField, ageField, phoneField, addressField;

    JComboBox<String> bloodBox;

    JRadioButton male, female;

    JCheckBox terms;

    JButton registerButton, resetButton;

    int donorCount = 1;

    // Database Connection
    Connection con;

    Q2_3()
    {
        setTitle("Donor Registration Form");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 255));

        // Label Panel
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

        JPanel red_panel = new JPanel();
        red_panel.setLayout(null);
        red_panel.setBackground(new Color(150, 00, 00));
        red_panel.setBounds(0, 20, (int) screen.getWidth(), 50);
        panel.add(red_panel);

        // Heading
        JLabel heading = new JLabel("Donor Registration");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(Color.WHITE);
        heading.setBounds(140, 5, 300, 40);
        red_panel.add(heading);

        // Donor ID
        JLabel idLabel = new JLabel("Donor ID:");
        idLabel.setBounds(55, 100, 130, 30);
        panel.add(idLabel);

        idField = new JTextField("D001");
        idField.setBounds(200, 100, 270, 32);
        idField.setEditable(false);
        panel.add(idField);

        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(55, 150, 130, 30);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(200, 150, 270, 32);
        panel.add(nameField);

        // Age
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(55, 200, 130, 30);
        panel.add(ageLabel);

        ageField = new JTextField();
        ageField.setBounds(200, 200, 270, 32);
        panel.add(ageField);

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(55, 250, 130, 30);
        panel.add(genderLabel);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        male.setBounds(200, 250, 80, 30);
        female.setBounds(290, 250, 100, 30);

        male.setBackground(panel.getBackground());
        female.setBackground(panel.getBackground());

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        panel.add(male);
        panel.add(female);

        // Phone
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(55, 300, 130, 30);
        panel.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(200, 300, 270, 32);
        panel.add(phoneField);

        // Address
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(55, 350, 130, 30);
        panel.add(addressLabel);

        addressField = new JTextField();
        addressField.setBounds(200, 350, 270, 32);
        panel.add(addressField);

        // Blood Group
        JLabel bloodLabel = new JLabel("Blood Group:");
        bloodLabel.setBounds(55, 400, 130, 30);
        panel.add(bloodLabel);

        String groups[] = {
                "Select Blood Group",
                "A+", "A-", "B+", "B-",
                "AB+", "AB-", "O+", "O-"
        };

        bloodBox = new JComboBox<>(groups);
        bloodBox.setBounds(200, 400, 270, 32);
        panel.add(bloodBox);

        // Checkbox
        terms = new JCheckBox("I confirm the details are correct");
        terms.setBounds(100, 450, 350, 30);
        terms.setBackground(panel.getBackground());
        panel.add(terms);

        // Register Button
        registerButton = new JButton("REGISTER");
        registerButton.setBounds(100, 500, 150, 40);
        registerButton.setBackground(new Color(150, 00, 00));
        registerButton.setForeground(Color.WHITE);
        panel.add(registerButton);

        // Reset Button
        resetButton = new JButton("RESET");
        resetButton.setBounds(270, 500, 150, 40);
        panel.add(resetButton);

        // Register Action
        registerButton.addActionListener(e -> {

            if (nameField.getText().trim().isEmpty() ||
                    ageField.getText().trim().isEmpty() ||
                    phoneField.getText().trim().isEmpty() ||
                    addressField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this, "Please fill all fields!");

            } else if (!ageField.getText().matches("[0-9]+")) {

                JOptionPane.showMessageDialog(
                        this, "Enter valid age!");

            } else if (!phoneField.getText().matches("[0-9]{10}")) {

                JOptionPane.showMessageDialog(
                        this, "Enter valid 10-digit phone number!");

            } else if (!male.isSelected() && !female.isSelected()) {

                JOptionPane.showMessageDialog(
                        this, "Please select gender!");

            } else if (bloodBox.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(
                        this, "Please select blood group!");

            } else if (!terms.isSelected()) {

                JOptionPane.showMessageDialog(
                        this, "Please confirm the details!");

            } else {

                try {

                    // Load MySQL Driver
                    Class.forName("com.mysql.cj.jdbc.Driver");

                    // Establish Connection
                    con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/donor_db",
                            "root",
                            "root"
                    );

                    // Insert Query



                    String query = "INSERT INTO donors VALUES (?, ?, ?, ?, ?, ?, ?)";

                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setString(1, idField.getText());
                    ps.setString(2, nameField.getText());
                    ps.setInt(3, Integer.parseInt(ageField.getText()));
                    ps.setString(4, phoneField.getText());
                    ps.setString(5, addressField.getText());

                    ps.setString(6, bloodBox.getSelectedItem().toString());

                    if (male.isSelected()) {
                        ps.setString(7, "Male");
                    } else {
                        ps.setString(7, "Female");
                    }

                    // Execute Query
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(
                            this,
                            "Registration Successful!\n" +
                                    "Donor ID: " + idField.getText() +
                                    "\nName: " + nameField.getText() +
                                    "\nBlood Group: " + bloodBox.getSelectedItem()
                    );

                    donorCount++;

                    idField.setText(
                            String.format("D%03d", donorCount));

                    // Close Connection
                    ps.close();
                    con.close();

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            this, "Database Error: " + ex.getMessage());
                }
            }
        });

        // Reset Action
        resetButton.addActionListener(e -> {

            nameField.setText("");
            ageField.setText("");
            phoneField.setText("");
            addressField.setText("");

            bloodBox.setSelectedIndex(0);

            genderGroup.clearSelection();

            terms.setSelected(false);
        });

        add(panel);
        setVisible(true);
    }
}