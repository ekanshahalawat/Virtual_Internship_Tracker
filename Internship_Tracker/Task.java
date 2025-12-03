package Internship_Tracker;

import java.io.Serializable;
import java.time.LocalDate;

public class Task implements Serializable {
    private static final long serialVersionUID = 1L;

    private String title;
    private String status;
    private LocalDate deadline;
    private LocalDate completedDate;
    private String feedback;

    public Task(String title, LocalDate deadline) {
        this.title = title;
        this.deadline = deadline;
        this.status = "Assigned";
        this.completedDate = null;
        this.feedback = "";
    }

    // Update status of the task
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        if (newStatus.equalsIgnoreCase("Completed")) {
            this.completedDate = LocalDate.now();
        }
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public LocalDate getCompletedDate() {
        return completedDate;
    }

    public String getFeedback() {
        return feedback;
    }

    // Setter for feedback
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    @Override
    public String toString() {
        return "Task{" +
                "title='" + title + '\'' +
                ", status='" + status + '\'' +
                ", deadline=" + deadline +
                ", completedDate=" + completedDate +
                ", feedback='" + feedback + '\'' +
                '}';
    }
}
