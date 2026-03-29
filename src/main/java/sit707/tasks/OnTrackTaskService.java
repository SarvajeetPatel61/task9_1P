package sit707.tasks;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * OnTrackTaskService — FULL IMPLEMENTATION (TDD Green Phase).
 *
 * Student Name : Sarvajeet Patel
 * Student ID   : 224888873
 *
 * Function: OnTrack Task Inbox Service
 *
 * TDD Step 2 (Green): Implement all methods so all unit tests pass.
 * TDD Step 3 (Refactor): Code is clean, consistent, and well-documented.
 *
 * Simulates the OnTrack task management backend:
 *   - Students can submit tasks
 *   - Tutors can mark tasks complete or needs_work
 *   - Students can check task status
 *   - Students can check their inbox count
 *   - System can check if a task is overdue
 */
public class OnTrackTaskService {

    // Stores task statuses: key = "studentId:taskId", value = status
    private final Map<String, String> taskStatusMap = new HashMap<>();

    // Stores submitted tasks per student: key = studentId, value = list of taskIds
    private final Map<String, List<String>> studentInbox = new HashMap<>();

    // Stores assigned tasks per student
    private final Map<String, List<String>> assignedTasks = new HashMap<>();

    /**
     * Submit a task for a student.
     * Returns "submitted" on success, "failed" if inputs are invalid.
     */
    public String submitTask(String studentId, String taskId) {
        if (studentId == null || studentId.isEmpty()) return "failed";
        if (taskId == null || taskId.isEmpty()) return "failed";

        String key = studentId + ":" + taskId;
        taskStatusMap.put(key, "submitted");

        studentInbox.computeIfAbsent(studentId, k -> new ArrayList<>()).add(taskId);

        return "submitted";
    }

    /**
     * Get the current status of a task for a student.
     * Returns: "not_submitted", "submitted", "needs_work", "complete", or "unknown"
     */
    public String getTaskStatus(String studentId, String taskId) {
        if (studentId == null || taskId == null) return "unknown";

        String key = studentId + ":" + taskId;
        return taskStatusMap.getOrDefault(key, "not_submitted");
    }

    /**
     * Mark a task as complete (tutor action).
     */
    public void markTaskComplete(String studentId, String taskId) {
        if (studentId == null || taskId == null) return;
        String key = studentId + ":" + taskId;
        taskStatusMap.put(key, "complete");
    }

    /**
     * Mark a task as needs_work (tutor action).
     */
    public void markTaskNeedsWork(String studentId, String taskId) {
        if (studentId == null || taskId == null) return;
        String key = studentId + ":" + taskId;
        taskStatusMap.put(key, "needs_work");
    }

    /**
     * Check if a task is overdue.
     * Returns true if dueDate is strictly before currentDate (format: YYYY-MM-DD).
     * Returns false for null/invalid dates.
     */
    public boolean isTaskOverdue(String dueDate, String currentDate) {
        if (dueDate == null || currentDate == null) return false;
        return dueDate.compareTo(currentDate) < 0;
    }

    /**
     * Get the number of tasks submitted by a student (inbox count).
     * Returns 0 for null or unknown student.
     */
    public int getInboxCount(String studentId) {
        if (studentId == null) return 0;
        List<String> inbox = studentInbox.get(studentId);
        return inbox == null ? 0 : inbox.size();
    }

    /**
     * Get total number of tasks assigned to a student.
     * Returns 0 for null or unknown student.
     */
    public int getTotalTasksForStudent(String studentId) {
        if (studentId == null) return 0;
        List<String> tasks = assignedTasks.get(studentId);
        return tasks == null ? 0 : tasks.size();
    }

    /**
     * Assign a task to a student.
     */
    public void assignTask(String studentId, String taskId) {
        if (studentId == null || taskId == null) return;
        assignedTasks.computeIfAbsent(studentId, k -> new ArrayList<>()).add(taskId);
    }
}
