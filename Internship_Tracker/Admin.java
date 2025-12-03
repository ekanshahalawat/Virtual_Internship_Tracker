package Internship_Tracker;

import java.time.LocalDate;

public class Admin {
    private TrackerData data;

    public Admin(TrackerData data) {
        this.data = data;
    }

    public void addIntern(String name, String email, String internId) {
        Intern intern = new Intern(name, email, internId);
        data.addIntern(intern);
    }

    public void assignTask(Intern intern, String title, LocalDate deadline) {
        Task task = new Task(title, deadline);
        intern.addTask(task);
        data.saveData();

        // ✅ Send Email Notification
        String subject = "New Task Assigned: " + title;
        String body = "Hello " + intern.getName() +
                      ",\n\nA new task has been assigned to you:\n" +
                      "Task: " + title + "\nDeadline: " + deadline +
                      "\n\nGood luck!\nAdmin - Virtual Internship Tracker";
        EmailSender.sendEmail(intern.getEmail(), subject, body);
    }

    public void updateTaskStatus(Task task, String status) {
        task.updateStatus(status);
        data.saveData();

        // ✅ Send Email when completed
        if (status.equalsIgnoreCase("Completed")) {
            String subject = "Task Completed Confirmation";
            String body = "Your task '" + task.getTitle() + "' has been marked as Completed on " + task.getCompletedDate();
            // Find intern email (optional)
        }
    }

    public void giveFeedback(Task task, String feedback) {
        task.setFeedback(feedback);
        data.saveData();
    }
}
