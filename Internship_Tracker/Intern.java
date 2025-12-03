package Internship_Tracker;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Intern implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name, email, internId;
    private List<Task> tasks = new ArrayList<>();

    public Intern(String name, String email, String internId) {
        this.name = name;
        this.email = email;
        this.internId = internId;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getInternId() {
        return internId;
    }

    // 🟢 Calculate progress percentage
    public int getProgress() {
        if (tasks.isEmpty()) return 0;
        int completed = 0;
        for (Task t : tasks) {
            if ("Completed".equalsIgnoreCase(t.getStatus())) {
                completed++;
            }
        }
        return (completed * 100) / tasks.size();
    }

    @Override
    public String toString() {
        return name + " (" + getProgress() + "%)";
    }
}
