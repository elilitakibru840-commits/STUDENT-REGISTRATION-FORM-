/**
 * Author      : Elilta Kibru
 * Assignment  : OOP Individual Assignment – Question 2
 * Description : Java Swing Student Registration Form with Submit, Clear, and Exit buttons.
 *               Demonstrates Swing components, layout managers, and event handling.
 */

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistrationForm extends JFrame implements ActionListener {

    // ── Personal Information fields ──────────────────────────────────────────
    private JTextField txtFullName, txtStudentID, txtEmail, txtPhone;
    private JPasswordField txtPassword;
    private JRadioButton rbMale, rbFemale;
    private ButtonGroup genderGroup;
    private JTextField txtDOB; // Simulating date field with a text field

    // ── Department ───────────────────────────────────────────────────────────
    private JComboBox<String> cbDepartment;

    // ── Programming Skills (checkboxes) ──────────────────────────────────────
    private JCheckBox chkJava, chkCpp, chkPython, chkJS, chkOther;
    private JTextField txtOtherSkill;

    // ── Course Selection (checkboxes in a scroll pane) ────────────────────────
    private JCheckBox chkDS, chkOOP, chkDB, chkOS, chkWeb;

    // ── Address ───────────────────────────────────────────────────────────────
    private JTextArea txtAddress;

    // ── Buttons ───────────────────────────────────────────────────────────────
    private JButton btnSubmit, btnClear, btnExit;

    // ─────────────────────────────────────────────────────────────────────────
    public StudentRegistrationForm() {
        // Frame setup
        setTitle("Student Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 600);
        setLocationRelativeTo(null); // Center on screen
        setResizable(false);

        // Main container with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ── Center: two-column content panel ─────────────────────────────────
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        contentPanel.add(buildLeftPanel());
        contentPanel.add(buildRightPanel());
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // ── Bottom: button panel ──────────────────────────────────────────────
        mainPanel.add(buildButtonPanel(), BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    // ── Left panel: Personal Information + Course Selection ──────────────────
    private JPanel buildLeftPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));

        // ── Personal Information ──────────────────────────────────────────────
        JPanel personal = new JPanel(new GridBagLayout());
        personal.setBorder(new TitledBorder("Personal Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Full Name
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        personal.add(new JLabel("Full Name:"), gbc);
        txtFullName = new JTextField(15);
        gbc.gridx = 1; gbc.weightx = 1;
        personal.add(txtFullName, gbc);

        // Student ID
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        personal.add(new JLabel("Student ID:"), gbc);
        txtStudentID = new JTextField(15);
        gbc.gridx = 1; gbc.weightx = 1;
        personal.add(txtStudentID, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        personal.add(new JLabel("Password:"), gbc);
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1; gbc.weightx = 1;
        personal.add(txtPassword, gbc);

        // Gender
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        personal.add(new JLabel("Gender:"), gbc);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        rbMale   = new JRadioButton("Male", true);
        rbFemale = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);
        gbc.gridx = 1; gbc.weightx = 1;
        personal.add(genderPanel, gbc);

        // Date of Birth
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        personal.add(new JLabel("Date of Birth:"), gbc);
        txtDOB = new JTextField("dd/mm/yyyy", 15);
        gbc.gridx = 1; gbc.weightx = 1;
        personal.add(txtDOB, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        personal.add(new JLabel("Email:"), gbc);
        txtEmail = new JTextField(15);
        gbc.gridx = 1; gbc.weightx = 1;
        personal.add(txtEmail, gbc);

        // Phone
        gbc.gridx = 0; gbc.gridy = 6; gbc.weightx = 0;
        personal.add(new JLabel("Phone:"), gbc);
        txtPhone = new JTextField(15);
        gbc.gridx = 1; gbc.weightx = 1;
        personal.add(txtPhone, gbc);

        // ── Course Selection ──────────────────────────────────────────────────
        JPanel courses = new JPanel(new BorderLayout());
        courses.setBorder(new TitledBorder("Course Selection"));

        JPanel courseInner = new JPanel(new GridLayout(0, 1, 2, 2));
        courseInner.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 4));
        courseInner.add(new JLabel("Select Courses:"));
        chkDS  = new JCheckBox("Data Structures");
        chkOOP = new JCheckBox("Object Oriented Programming");
        chkDB  = new JCheckBox("Database Systems");
        chkOS  = new JCheckBox("Operating Systems");
        chkWeb = new JCheckBox("Web Development");
        courseInner.add(chkDS);
        courseInner.add(chkOOP);
        courseInner.add(chkDB);
        courseInner.add(chkOS);
        courseInner.add(chkWeb);

        JScrollPane scrollCourses = new JScrollPane(courseInner);
        scrollCourses.setPreferredSize(new Dimension(200, 130));
        courses.add(scrollCourses, BorderLayout.CENTER);

        panel.add(personal, BorderLayout.CENTER);
        panel.add(courses, BorderLayout.SOUTH);
        return panel;
    }

    // ── Right panel: Department + Skills + Address ────────────────────────────
    private JPanel buildRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));

        // ── Department ────────────────────────────────────────────────────────
        JPanel deptPanel = new JPanel(new GridBagLayout());
        deptPanel.setBorder(new TitledBorder("Department"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        deptPanel.add(new JLabel("Select Department:"), gbc);
        cbDepartment = new JComboBox<>(new String[]{
            "Computer Science", "Information Technology",
            "Software Engineering", "Electrical Engineering", "Other"
        });
        gbc.gridx = 1; gbc.weightx = 1;
        deptPanel.add(cbDepartment, gbc);

        // ── Programming Skills ────────────────────────────────────────────────
        JPanel skillsPanel = new JPanel(new GridLayout(0, 1, 2, 2));
        skillsPanel.setBorder(new TitledBorder("Programming Skills (Select all that apply)"));
        chkJava   = new JCheckBox("Java",       true);
        chkCpp    = new JCheckBox("C++",        true);
        chkPython = new JCheckBox("Python");
        chkJS     = new JCheckBox("JavaScript", true);
        chkOther  = new JCheckBox("Other");
        txtOtherSkill = new JTextField("Specify other skill");
        txtOtherSkill.setEnabled(false);

        // Enable/disable "Other" text field based on checkbox
        chkOther.addItemListener(e ->
            txtOtherSkill.setEnabled(chkOther.isSelected())
        );

        JPanel otherRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        otherRow.add(chkOther);
        otherRow.add(txtOtherSkill);

        skillsPanel.add(chkJava);
        skillsPanel.add(chkCpp);
        skillsPanel.add(chkPython);
        skillsPanel.add(chkJS);
        skillsPanel.add(otherRow);

        // ── Address ───────────────────────────────────────────────────────────
        JPanel addrPanel = new JPanel(new BorderLayout());
        addrPanel.setBorder(new TitledBorder("Address"));
        txtAddress = new JTextArea(4, 20);
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        JScrollPane scrollAddr = new JScrollPane(txtAddress);
        addrPanel.add(new JLabel("Address:"), BorderLayout.NORTH);
        addrPanel.add(scrollAddr, BorderLayout.CENTER);

        // ── Assemble right panel ──────────────────────────────────────────────
        JPanel topRight = new JPanel(new BorderLayout(0, 10));
        topRight.add(deptPanel, BorderLayout.NORTH);
        topRight.add(skillsPanel, BorderLayout.CENTER);

        panel.add(topRight, BorderLayout.CENTER);
        panel.add(addrPanel, BorderLayout.SOUTH);
        return panel;
    }

    // ── Button panel ──────────────────────────────────────────────────────────
    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 8));

        btnSubmit = new JButton("Submit");
        btnSubmit.setIcon(UIManager.getIcon("FileView.floppyDriveIcon"));
        btnSubmit.setBackground(new Color(70, 130, 180));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFocusPainted(false);

        btnClear = new JButton("Clear");
        btnClear.setBackground(new Color(240, 200, 80));
        btnClear.setFocusPainted(false);

        btnExit = new JButton("Exit");
        btnExit.setBackground(new Color(200, 60, 60));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFocusPainted(false);

        // Register this form as the ActionListener for all buttons
        btnSubmit.addActionListener(this);
        btnClear.addActionListener(this);
        btnExit.addActionListener(this);

        panel.add(btnSubmit);
        panel.add(btnClear);
        panel.add(btnExit);
        return panel;
    }

    // ── ActionListener: handles all button clicks ─────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnSubmit) {
            handleSubmit();
        } else if (src == btnClear) {
            handleClear();
        } else if (src == btnExit) {
            handleExit();
        }
    }

    // ── (a) Submit: gather all data and show in dialog ────────────────────────
    private void handleSubmit() {
        // Basic validation
        if (txtFullName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Full Name is required.", "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Collect gender
        String gender = rbMale.isSelected() ? "Male" : "Female";

        // Collect selected courses
        StringBuilder courses = new StringBuilder();
        if (chkDS.isSelected())  courses.append("Data Structures, ");
        if (chkOOP.isSelected()) courses.append("OOP, ");
        if (chkDB.isSelected())  courses.append("Database Systems, ");
        if (chkOS.isSelected())  courses.append("Operating Systems, ");
        if (chkWeb.isSelected()) courses.append("Web Development, ");
        String courseList = courses.length() > 0
            ? courses.substring(0, courses.length() - 2) : "None";

        // Collect selected skills
        StringBuilder skills = new StringBuilder();
        if (chkJava.isSelected())   skills.append("Java, ");
        if (chkCpp.isSelected())    skills.append("C++, ");
        if (chkPython.isSelected()) skills.append("Python, ");
        if (chkJS.isSelected())     skills.append("JavaScript, ");
        if (chkOther.isSelected())  skills.append(txtOtherSkill.getText().trim()).append(", ");
        String skillList = skills.length() > 0
            ? skills.substring(0, skills.length() - 2) : "None";

        // Build summary message
        String message =
            "===== Student Registration Summary =====\n\n" +
            "Full Name    : " + txtFullName.getText().trim()          + "\n" +
            "Student ID   : " + txtStudentID.getText().trim()         + "\n" +
            "Gender       : " + gender                                + "\n" +
            "Date of Birth: " + txtDOB.getText().trim()               + "\n" +
            "Email        : " + txtEmail.getText().trim()             + "\n" +
            "Phone        : " + txtPhone.getText().trim()             + "\n\n" +
            "Department   : " + cbDepartment.getSelectedItem()        + "\n" +
            "Skills       : " + skillList                             + "\n" +
            "Courses      : " + courseList                            + "\n\n" +
            "Address      : " + txtAddress.getText().trim()           + "\n";

        JOptionPane.showMessageDialog(this, message,
            "Registration Submitted", JOptionPane.INFORMATION_MESSAGE);
    }

    // ── (b) Clear: reset all fields ───────────────────────────────────────────
    private void handleClear() {
        txtFullName.setText("");
        txtStudentID.setText("");
        txtPassword.setText("");
        txtDOB.setText("dd/mm/yyyy");
        txtEmail.setText("");
        txtPhone.setText("");
        rbMale.setSelected(true);
        cbDepartment.setSelectedIndex(0);
        chkJava.setSelected(false);
        chkCpp.setSelected(false);
        chkPython.setSelected(false);
        chkJS.setSelected(false);
        chkOther.setSelected(false);
        txtOtherSkill.setText("Specify other skill");
        txtOtherSkill.setEnabled(false);
        chkDS.setSelected(false);
        chkOOP.setSelected(false);
        chkDB.setSelected(false);
        chkOS.setSelected(false);
        chkWeb.setSelected(false);
        txtAddress.setText("");
    }

    // ── (c) Exit: confirm then close ─────────────────────────────────────────
    private void handleExit() {
        int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to exit?", "Exit",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // ── Entry point ───────────────────────────────────────────────────────────
    public static void main(String[] args) {
        // Run on the Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(() -> new StudentRegistrationForm());
    }
}
