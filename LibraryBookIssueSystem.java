package library;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

// ---------- Custom Exceptions ----------
class EmptyFieldException extends Exception {
    public EmptyFieldException(String msg) { super(msg); }
}
class InvalidRollNumberException extends Exception {
    public InvalidRollNumberException(String msg) { super(msg); }
}
class InvalidDateException extends Exception {
    public InvalidDateException(String msg) { super(msg); }
}
class NullSelectionException extends Exception {
    public NullSelectionException(String msg) { super(msg); }
}
// Custom user-defined exception
class RemarksTooLongException extends Exception {
    public RemarksTooLongException(String msg) { super(msg); }
}

// ---------- Main Class ----------
public class LibraryBookIssueSystem {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Library Book Issue System");
        frame.setSize(600, 505);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel titleLabel = new JLabel("Student & Book Details");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setBounds(30, 10, 300, 25);
        frame.getContentPane().add(titleLabel);

        // Labels and Fields
        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(30, 50, 120, 25);
        JTextField nameField = new JTextField();
        nameField.setBounds(160, 50, 200, 25);

        JLabel rollLabel = new JLabel("Roll Number:");
        rollLabel.setBounds(30, 90, 120, 25);
        JTextField rollField = new JTextField();
        rollField.setBounds(160, 90, 200, 25);

        JLabel bookTitleLabel = new JLabel("Book Title:");
        bookTitleLabel.setBounds(30, 130, 120, 25);
        JTextField bookTitleField = new JTextField();
        bookTitleField.setBounds(160, 130, 200, 25);

        JLabel categoryLabel = new JLabel("Book Category:");
        categoryLabel.setBounds(30, 170, 120, 25);
        JComboBox<String> categoryBox = new JComboBox<>(new String[]{"Programming", "AI", "Databases", "Networking"});
        categoryBox.setSelectedIndex(-1);
        categoryBox.setBounds(160, 170, 200, 25);

        JLabel editionLabel = new JLabel("Book Edition:");
        editionLabel.setBounds(30, 210, 120, 25);
        JRadioButton newEdition = new JRadioButton("New Edition");
        JRadioButton oldEdition = new JRadioButton("Old Edition");
        ButtonGroup editionGroup = new ButtonGroup();
        editionGroup.add(newEdition);
        editionGroup.add(oldEdition);
        newEdition.setBounds(160, 210, 100, 25);
        oldEdition.setBounds(270, 210, 100, 25);

        JLabel issueLabel = new JLabel("Issue Date (d-M-yyyy):");
        issueLabel.setBounds(30, 250, 180, 25);
        JTextField issueDateField = new JTextField();
        issueDateField.setBounds(210, 250, 150, 25);

        JLabel returnLabel = new JLabel("Return Date (d-M-yyyy):");
        returnLabel.setBounds(30, 290, 180, 25);
        JTextField returnDateField = new JTextField();
        returnDateField.setBounds(210, 290, 150, 25);

        JLabel remarksLabel = new JLabel("Remarks:");
        remarksLabel.setBounds(30, 330, 120, 25);
        JTextArea remarksArea = new JTextArea();
        remarksArea.setBounds(160, 330, 200, 40);

        JButton issueBtn = new JButton("Issue Book");
        issueBtn.setBounds(72, 410, 120, 30);
        issueBtn.setBackground(Color.GREEN);

        JButton resetBtn = new JButton("Reset");
        resetBtn.setBounds(248, 410, 120, 30);
        resetBtn.setBackground(Color.YELLOW);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(421, 410, 120, 30);
        exitBtn.setBackground(Color.RED);

        // Add components
        frame.getContentPane().add(nameLabel); frame.getContentPane().add(nameField);
        frame.getContentPane().add(rollLabel); frame.getContentPane().add(rollField);
        frame.getContentPane().add(bookTitleLabel); frame.getContentPane().add(bookTitleField);
        frame.getContentPane().add(categoryLabel); frame.getContentPane().add(categoryBox);
        frame.getContentPane().add(editionLabel); frame.getContentPane().add(newEdition); frame.getContentPane().add(oldEdition);
        frame.getContentPane().add(issueLabel); frame.getContentPane().add(issueDateField);
        frame.getContentPane().add(returnLabel); frame.getContentPane().add(returnDateField);
        frame.getContentPane().add(remarksLabel); frame.getContentPane().add(remarksArea);
        frame.getContentPane().add(issueBtn); frame.getContentPane().add(resetBtn); frame.getContentPane().add(exitBtn);

        // ---------- Button Actions ----------
        issueBtn.addActionListener(e -> {
            try {
                // Empty field check
                if (nameField.getText().isEmpty() || rollField.getText().isEmpty() ||
                    bookTitleField.getText().isEmpty() || issueDateField.getText().isEmpty() ||
                    returnDateField.getText().isEmpty()) {
                    throw new EmptyFieldException("All required fields must be filled!");
                }

                // Roll number validation
                if (!rollField.getText().matches("\\d+")) {
                    throw new InvalidRollNumberException("Roll number must contain digits only!");
                }

                // Category selection
                if (categoryBox.getSelectedItem() == null) {
                    throw new NullSelectionException("Please select a book category!");
                }

                // Edition selection
                if (!newEdition.isSelected() && !oldEdition.isSelected()) {
                    throw new NullSelectionException("Please select book edition!");
                }

                // Remarks length check
                if (remarksArea.getText().length() > 100) {
                    throw new RemarksTooLongException("Remarks cannot exceed 100 characters!");
                }

                // Date validation
                try {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-M-yyyy");
                    LocalDate issueDate = LocalDate.parse(issueDateField.getText(), formatter);
                    LocalDate returnDate = LocalDate.parse(returnDateField.getText(), formatter);

                    if (returnDate.isBefore(issueDate)) {
                        throw new InvalidDateException("Return date cannot be earlier than issue date!");
                    }

                    // ✅ Success Message (only once)
                    JOptionPane.showMessageDialog(frame, "Book issued successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    JOptionPane.showMessageDialog(frame, "Operation Completed", "Info", JOptionPane.INFORMATION_MESSAGE);

                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid date format! Please use d-M-yyyy.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (EmptyFieldException | InvalidRollNumberException | InvalidDateException |
                     NullSelectionException | RemarksTooLongException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid number format!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        resetBtn.addActionListener(e -> {
            nameField.setText("");
            rollField.setText("");
            bookTitleField.setText("");
            issueDateField.setText("");
            returnDateField.setText("");
            remarksArea.setText("");
            categoryBox.setSelectedIndex(-1);
            editionGroup.clearSelection();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }
}
