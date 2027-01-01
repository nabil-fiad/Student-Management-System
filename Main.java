package Gui;
import Class.*;
import javax.swing.*;
import java.awt.event.*;

public class Main extends JFrame implements ActionListener {

    Student[] students = new Student[500];
    int count = 0;

    JTextField idField, nameField, deptField, cgpaField;
    JButton addButton, searchButton, updateButton, deleteButton;
    JTextArea area;

    public Main() {
        super("Student Management System");
        setSize(500, 450);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel idLabel = new JLabel("ID:");
        idLabel.setBounds(30, 20, 100, 25);
        add(idLabel);
        idField = new JTextField();
        idField.setBounds(140, 20, 200, 25);
        add(idField);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 55, 100, 25);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(140, 55, 200, 25);
        add(nameField);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(30, 90, 100, 25);
        add(deptLabel);
        deptField = new JTextField();
        deptField.setBounds(140, 90, 200, 25);
        add(deptField);

        JLabel cgpaLabel = new JLabel("CGPA:");
        cgpaLabel.setBounds(30, 125, 100, 25);
        add(cgpaLabel);
        cgpaField = new JTextField();
        cgpaField.setBounds(140, 125, 200, 25);
        add(cgpaField);

        addButton = new JButton("Add");
        addButton.setBounds(30, 175, 100, 30);
        addButton.addActionListener(this);
        add(addButton);

        searchButton = new JButton("Search");
        searchButton.setBounds(140, 175, 100, 30);
        searchButton.addActionListener(this);
        add(searchButton);

        updateButton = new JButton("Update");
        updateButton.setBounds(250, 175, 100, 30);
        updateButton.addActionListener(this);
        add(updateButton);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(360, 175, 100, 30);
        deleteButton.addActionListener(this);
        add(deleteButton);

        area = new JTextArea();
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(30, 225, 430, 160);
        add(scroll);

        setVisible(true);
    }
    int findStudent(String id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
        public void actionPerformed(ActionEvent e) {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String dept = deptField.getText().trim();
        String cgpa = cgpaField.getText().trim();

        if (id.isEmpty()) {
            showMessage("Please enter ID");
            return;
        }
        int index = findStudent(id);
        boolean missing = name.isEmpty() || dept.isEmpty() || cgpa.isEmpty();

        if (e.getSource() == addButton) {
            if (index != -1) {
                showMessage("This ID already exists");
            } else if (missing) {
                showMessage("Please fill all fields");
            } else if (count == 500) {
                showMessage("List is full");
            } else {
                students[count] = new Student(id, name, dept, cgpa);
                count++;
                clearFields();
                showMessage("Student added");
            }
        } else if (index == -1) {
            showMessage("Student not found");
        } else if (e.getSource() == searchButton) {
            nameField.setText(students[index].getName());
            deptField.setText(students[index].getDepartment());
            cgpaField.setText(students[index].getCgpa());
            showMessage(students[index].getDetails());
        } else if (e.getSource() == updateButton) {
            if (missing) {
                showMessage("Please fill all fields");
            } else {
                students[index].setName(name);
                students[index].setDepartment(dept);
                students[index].setCgpa(cgpa);
                clearFields();
                showMessage("Student updated");
            }
        } else if (e.getSource() == deleteButton) {
            for (int i = index; i < count - 1; i++) {
                students[i] = students[i + 1];
            }
            count--;
            students[count] = null;
            clearFields();
            showMessage("Student deleted");
        }

        showAll();
    }

    void showAll() {
        area.setText("");
        for (int i = 0; i < count; i++) {
            Person p = students[i]; 
            area.append(p.getDetails() + "\n");
        }
    }
    void clearFields() {
        idField.setText("");
        nameField.setText("");
        deptField.setText("");
        cgpaField.setText("");
    }
    void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
    public static void main(String[] args) {
        new Main();
    }
}
