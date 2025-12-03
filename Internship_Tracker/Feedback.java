package Internship_Tracker;

import java.io.Serializable;

public class Feedback implements Serializable {
    private static final long serialVersionUID = 1L;
    private String taskTitle;
    private String feedbackText;

    public Feedback(String taskTitle, String feedbackText) {
        this.taskTitle = taskTitle;
        this.feedbackText = feedbackText;
    }

    public String getTaskTitle() { return taskTitle; }
    public String getFeedbackText() { return feedbackText; }

    @Override
    public String toString() {
        return taskTitle + " → " + feedbackText;
    }
}
