package sit707.tasks;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * OnTrackTaskServiceTest — TDD unit tests for OnTrackTaskService.
 *
 * Student Name : Sarvajeet Patel
 * Student ID   : 224888873
 *
 * TDD Strategy:
 *   Step 1 (Red)   — Write tests first. All tests fail because
 *                    OnTrackTaskService does not exist yet.
 *   Step 2 (Green) — Implement OnTrackTaskService to make tests pass.
 *   Step 3 (Refactor) — Clean up code while keeping tests green.
 *
 * Function: OnTrack Task Inbox Service
 *   Allows students to submit tasks, check task status,
 *   check deadlines, and view their task inbox.
 */
public class OnTrackTaskServiceTest {

    private OnTrackTaskService service;

    @Before
    public void setup() {
        service = new OnTrackTaskService();
    }

    // ── Identity tests ────────────────────────────────────────────────

    @Test
    public void testStudentIdentity() {
        Assert.assertNotNull("224888873");
    }

    @Test
    public void testStudentName() {
        Assert.assertNotNull("Sarvajeet Patel");
    }

    // ══════════════════════════════════════════════════════════════════
    // submitTask() tests
    // ══════════════════════════════════════════════════════════════════

    @Test
    public void testSubmitTask_ValidInput_ReturnsSubmitted() {
        // TC1: Valid student and task → returns "submitted"
        String result = service.submitTask("S001", "task1");
        Assert.assertEquals("submitted", result);
        System.out.println("TC1 [submit valid] >> " + result);
    }

    @Test
    public void testSubmitTask_NullStudentId_ReturnsFailed() {
        // TC2: Null student ID → returns "failed"
        String result = service.submitTask(null, "task1");
        Assert.assertEquals("failed", result);
        System.out.println("TC2 [submit null studentId] >> " + result);
    }

    @Test
    public void testSubmitTask_NullTaskId_ReturnsFailed() {
        // TC3: Null task ID → returns "failed"
        String result = service.submitTask("S001", null);
        Assert.assertEquals("failed", result);
        System.out.println("TC3 [submit null taskId] >> " + result);
    }

    @Test
    public void testSubmitTask_EmptyStudentId_ReturnsFailed() {
        // TC4: Empty student ID → returns "failed"
        String result = service.submitTask("", "task1");
        Assert.assertEquals("failed", result);
        System.out.println("TC4 [submit empty studentId] >> " + result);
    }

    @Test
    public void testSubmitTask_EmptyTaskId_ReturnsFailed() {
        // TC5: Empty task ID → returns "failed"
        String result = service.submitTask("S001", "");
        Assert.assertEquals("failed", result);
        System.out.println("TC5 [submit empty taskId] >> " + result);
    }

    // ══════════════════════════════════════════════════════════════════
    // getTaskStatus() tests
    // ══════════════════════════════════════════════════════════════════

    @Test
    public void testGetTaskStatus_NotSubmitted_ReturnsNotSubmitted() {
        // TC6: Task not submitted yet → "not_submitted"
        String result = service.getTaskStatus("S001", "task2");
        Assert.assertEquals("not_submitted", result);
        System.out.println("TC6 [status not submitted] >> " + result);
    }

    @Test
    public void testGetTaskStatus_AfterSubmit_ReturnsSubmitted() {
        // TC7: After submitTask → status becomes "submitted"
        service.submitTask("S002", "task3");
        String result = service.getTaskStatus("S002", "task3");
        Assert.assertEquals("submitted", result);
        System.out.println("TC7 [status after submit] >> " + result);
    }

    @Test
    public void testGetTaskStatus_NullStudentId_ReturnsUnknown() {
        // TC8: Null student ID → "unknown"
        String result = service.getTaskStatus(null, "task1");
        Assert.assertEquals("unknown", result);
        System.out.println("TC8 [status null studentId] >> " + result);
    }

    @Test
    public void testGetTaskStatus_NullTaskId_ReturnsUnknown() {
        // TC9: Null task ID → "unknown"
        String result = service.getTaskStatus("S001", null);
        Assert.assertEquals("unknown", result);
        System.out.println("TC9 [status null taskId] >> " + result);
    }

    @Test
    public void testGetTaskStatus_MarkComplete_ReturnsComplete() {
        // TC10: Mark task as complete → status = "complete"
        service.submitTask("S003", "task4");
        service.markTaskComplete("S003", "task4");
        String result = service.getTaskStatus("S003", "task4");
        Assert.assertEquals("complete", result);
        System.out.println("TC10 [status marked complete] >> " + result);
    }

    @Test
    public void testGetTaskStatus_NeedsWork_ReturnsNeedsWork() {
        // TC11: Tutor marks task needs work → "needs_work"
        service.submitTask("S004", "task5");
        service.markTaskNeedsWork("S004", "task5");
        String result = service.getTaskStatus("S004", "task5");
        Assert.assertEquals("needs_work", result);
        System.out.println("TC11 [status needs_work] >> " + result);
    }

    // ══════════════════════════════════════════════════════════════════
    // isTaskOverdue() tests
    // ══════════════════════════════════════════════════════════════════

    @Test
    public void testIsTaskOverdue_PastDate_ReturnsTrue() {
        // TC12: Due date in the past → overdue = true
        boolean result = service.isTaskOverdue("2020-01-01", "2025-01-01");
        Assert.assertTrue(result);
        System.out.println("TC12 [overdue past date] >> " + result);
    }

    @Test
    public void testIsTaskOverdue_FutureDate_ReturnsFalse() {
        // TC13: Due date in the future → overdue = false
        boolean result = service.isTaskOverdue("2099-12-31", "2025-01-01");
        Assert.assertFalse(result);
        System.out.println("TC13 [overdue future date] >> " + result);
    }

    @Test
    public void testIsTaskOverdue_SameDate_ReturnsFalse() {
        // TC14: Due date = current date → not yet overdue
        boolean result = service.isTaskOverdue("2025-01-01", "2025-01-01");
        Assert.assertFalse(result);
        System.out.println("TC14 [overdue same date] >> " + result);
    }

    @Test
    public void testIsTaskOverdue_NullDueDate_ReturnsFalse() {
        // TC15: Null due date → treat as not overdue
        boolean result = service.isTaskOverdue(null, "2025-01-01");
        Assert.assertFalse(result);
        System.out.println("TC15 [overdue null dueDate] >> " + result);
    }

    // ══════════════════════════════════════════════════════════════════
    // getInboxCount() tests
    // ══════════════════════════════════════════════════════════════════

    @Test
    public void testGetInboxCount_NoTasks_ReturnsZero() {
        // TC16: New student with no submissions → inbox count = 0
        int result = service.getInboxCount("S999");
        Assert.assertEquals(0, result);
        System.out.println("TC16 [inbox count zero] >> " + result);
    }

    @Test
    public void testGetInboxCount_AfterOneSubmission_ReturnsOne() {
        // TC17: Submit one task → inbox count = 1
        service.submitTask("S010", "task6");
        int result = service.getInboxCount("S010");
        Assert.assertEquals(1, result);
        System.out.println("TC17 [inbox count after 1 submit] >> " + result);
    }

    @Test
    public void testGetInboxCount_AfterMultipleSubmissions_ReturnsCorrectCount() {
        // TC18: Submit 3 tasks → inbox count = 3
        service.submitTask("S011", "task7");
        service.submitTask("S011", "task8");
        service.submitTask("S011", "task9");
        int result = service.getInboxCount("S011");
        Assert.assertEquals(3, result);
        System.out.println("TC18 [inbox count after 3 submits] >> " + result);
    }

    @Test
    public void testGetInboxCount_NullStudentId_ReturnsZero() {
        // TC19: Null student ID → inbox count = 0
        int result = service.getInboxCount(null);
        Assert.assertEquals(0, result);
        System.out.println("TC19 [inbox count null studentId] >> " + result);
    }

    // ══════════════════════════════════════════════════════════════════
    // getTotalTasksForStudent() tests
    // ══════════════════════════════════════════════════════════════════

    @Test
    public void testGetTotalTasks_NoTasksAssigned_ReturnsZero() {
        // TC20: No tasks assigned to student → total = 0
        int result = service.getTotalTasksForStudent("S999");
        Assert.assertEquals(0, result);
        System.out.println("TC20 [total tasks zero] >> " + result);
    }

    @Test
    public void testGetTotalTasks_AfterAssignment_ReturnsCorrect() {
        // TC21: Assign 2 tasks → total = 2
        service.assignTask("S020", "task10");
        service.assignTask("S020", "task11");
        int result = service.getTotalTasksForStudent("S020");
        Assert.assertEquals(2, result);
        System.out.println("TC21 [total tasks after 2 assigned] >> " + result);
    }
}
