import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentGradeTrackerGUI extends JFrame {

    JTextField nameField, marksField;
    JLabel avgLabel, highLabel, lowLabel;
    DefaultTableModel tableModel;

    public StudentGradeTrackerGUI() {

        setTitle("Student Grade Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top Panel (Input)
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Marks:"));
        marksField = new JTextField();
        inputPanel.add(marksField);

        JButton addButton = new JButton("Add Student");
        inputPanel.add(addButton);

        JButton calcButton = new JButton("Calculate");
        inputPanel.add(calcButton);

        // Table
        tableModel = new DefaultTableModel(new String[]{"Name", "Marks"}, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Bottom Panel (Results)
        JPanel resultPanel = new JPanel(new GridLayout(3, 1));

        avgLabel = new JLabel("Average Marks: ");
        highLabel = new JLabel("Highest Marks: ");
        lowLabel = new JLabel("Lowest Marks: ");

        resultPanel.add(avgLabel);
        resultPanel.add(highLabel);
        resultPanel.add(lowLabel);

        // Add components to frame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);

        // Button Actions
        addButton.addActionListener(e -> {
            String name = nameField.getText();
            String marksText = marksField.getText();

            if (name.isEmpty() || marksText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter all fields");
                return;
            }

            int marks = Integer.parseInt(marksText);
            tableModel.addRow(new Object[]{name, marks});

            nameField.setText("");
            marksField.setText("");
        });

        calcButton.addActionListener(e -> {
            int rowCount = tableModel.getRowCount();
            if (rowCount == 0) return;

            int total = 0;
            int highest = Integer.MIN_VALUE;
            int lowest = Integer.MAX_VALUE;

            for (int i = 0; i < rowCount; i++) {
                int marks = (int) tableModel.getValueAt(i, 1);
                total += marks;
                if (marks > highest) highest = marks;
                if (marks < lowest) lowest = marks;
            }

            double avg = (double) total / rowCount;

            avgLabel.setText("Average Marks: " + avg);
            highLabel.setText("Highest Marks: " + highest);
            lowLabel.setText("Lowest Marks: " + lowest);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGradeTrackerGUI().setVisible(true);
        });
    }
}