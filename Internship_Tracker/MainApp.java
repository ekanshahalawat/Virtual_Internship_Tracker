package Internship_Tracker;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

public class MainApp extends JFrame {

    private static final long serialVersionUID = 1L;
    private TrackerData data = new TrackerData();
    private Admin admin = new Admin(data);

    private DefaultListModel<Intern> internModel = new DefaultListModel<>();
    private DefaultListModel<Task> taskModel = new DefaultListModel<>();

    private JList<Intern> internList = new JList<>(internModel);
    private JList<Task> taskList = new JList<>(taskModel);
    private JProgressBar progressBar = new JProgressBar(0, 100);

    public MainApp() {
        super("Virtual Internship Tracker");
        data.loadData();

        setLayout(new BorderLayout(10, 10));
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🟢 Left Panel - Interns
        JPanel internPanel = new JPanel(new BorderLayout());
        internPanel.setBorder(BorderFactory.createTitledBorder("Interns"));
        internPanel.add(new JScrollPane(internList), BorderLayout.CENTER);

        JButton addInternBtn = new JButton("Add Intern");
        internPanel.add(addInternBtn, BorderLayout.SOUTH);

        // 🟢 Right Panel - Tasks
        JPanel taskPanel = new JPanel(new BorderLayout());
        taskPanel.setBorder(BorderFactory.createTitledBorder("Tasks"));
        taskPanel.add(new JScrollPane(taskList), BorderLayout.CENTER);

        JPanel taskBtnPanel = new JPanel();
        JButton assignBtn = new JButton("Assign Task");
        JButton completeBtn = new JButton("Mark Complete");
        JButton feedbackBtn = new JButton("Give Feedback");

        taskBtnPanel.add(assignBtn);
        taskBtnPanel.add(completeBtn);
        taskBtnPanel.add(feedbackBtn);
        taskPanel.add(taskBtnPanel, BorderLayout.SOUTH);

        // 🟢 Progress Bar (Bottom)
        progressBar.setStringPainted(true);
        progressBar.setValue(0);
        progressBar.setString("Progress: 0%");
        add(progressBar, BorderLayout.SOUTH);

        // 🟢 Layout setup
        add(internPanel, BorderLayout.WEST);
        add(taskPanel, BorderLayout.CENTER);

        // 🟢 Event Handlers
        addInternBtn.addActionListener(e -> addInternDialog());
        assignBtn.addActionListener(e -> assignTaskDialog());
        completeBtn.addActionListener(e -> markTaskComplete());
        feedbackBtn.addActionListener(e -> feedbackDialog());
        internList.addListSelectionListener(e -> showInternTasks());

        loadInterns();
        setVisible(true);
    }

    // 🔵 Add Intern Dialog
    private void addInternDialog() {
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField idField = new JTextField();
        Object[] fields = {"Name:", nameField, "Email:", emailField, "Intern ID:", idField};

        int result = JOptionPane.showConfirmDialog(this, fields, "Add Intern", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Intern intern = new Intern(nameField.getText(), emailField.getText(), idField.getText());
            admin.addIntern(intern.getName(), intern.getEmail(), intern.getInternId());
            internModel.addElement(intern);
            data.saveData();
        }
    }

    // 🔵 Assign Task Dialog
    private void assignTaskDialog() {
        Intern intern = internList.getSelectedValue();
        if (intern == null) {
            JOptionPane.showMessageDialog(this, "Select an intern first!");
            return;
        }
        JTextField titleField = new JTextField();
        JTextField deadlineField = new JTextField("2025-12-31");
        Object[] fields = {"Task Title:", titleField, "Deadline (yyyy-MM-dd):", deadlineField};

        int result = JOptionPane.showConfirmDialog(this, fields, "Assign Task", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            admin.assignTask(intern, titleField.getText(), LocalDate.parse(deadlineField.getText()));
            data.saveData();
            showInternTasks();
        }
    }

    // 🔵 Mark Task Complete
    private void markTaskComplete() {
        Task task = taskList.getSelectedValue();
        if (task != null) {
            admin.updateTaskStatus(task, "Completed");
            data.saveData();
            showInternTasks(); // refresh progress
        } else {
            JOptionPane.showMessageDialog(this, "Select a task first!");
        }
    }

    // 🔵 Give Feedback Dialog
    private void feedbackDialog() {
        Task task = taskList.getSelectedValue();
        if (task == null) {
            JOptionPane.showMessageDialog(this, "Select a task first!");
            return;
        }
        String feedback = JOptionPane.showInputDialog(this, "Enter feedback:");
        if (feedback != null) {
            admin.giveFeedback(task, feedback);
            data.saveData();
            showInternTasks();
        }
    }

    // 🔵 Show tasks of selected intern
    private void showInternTasks() {
        taskModel.clear();
        Intern intern = internList.getSelectedValue();
        if (intern != null) {
            for (Task t : intern.getTasks()) {
                taskModel.addElement(t);
            }
            progressBar.setValue(intern.getProgress());
            progressBar.setString("Progress: " + intern.getProgress() + "%");
        } else {
            progressBar.setValue(0);
            progressBar.setString("Progress: 0%");
        }
    }

    // 🔵 Load interns on startup
    private void loadInterns() {
        for (Intern i : data.getInternList()) {
            internModel.addElement(i);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainApp::new);
    }
}
