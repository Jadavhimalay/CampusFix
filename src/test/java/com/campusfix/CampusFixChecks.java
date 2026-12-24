package com.campusfix;

import com.campusfix.dao.FeedbackDAO;
import com.campusfix.model.Complaint;
import com.campusfix.service.PasswordUtil;
import java.util.UUID;

/** Run as a Java main class. No database, GUI or external test library required. */
public final class CampusFixChecks {
    private static int passed;

    private static void check(boolean ok, String label) {
        if (!ok) throw new AssertionError(label);
        System.out.println("PASS " + label);
        passed++;
    }

    public static void main(String[] args) throws Exception {
        Complaint ticket = new Complaint(7, "IT", "Lab 2", "Router offline", "HIGH");
        check("PENDING".equals(ticket.getStatus()), "New tickets start pending");
        check(ticket.getStudentId() == 7, "Student ID");
        check("IT".equals(ticket.getCategory()), "Category");
        check("Lab 2".equals(ticket.getLocation()), "Location");
        check("HIGH".equals(ticket.getPriority()), "Priority");
        check(ticket.getAssignedStaffId() == null, "No initial assignment");
        ticket.setDepartmentId(3);
        check(ticket.getDepartmentId() == 3, "Department selection");
        for (int rating : new int[]{0, 6}) {
            try {
                new FeedbackDAO().submitFeedback(1, 7, rating, "test");
                throw new AssertionError("Invalid rating accepted");
            } catch (IllegalArgumentException expected) {
                check(true, "Rejected rating " + rating);
            }
        }
        String sample = UUID.randomUUID().toString();
        String hash = PasswordUtil.hashPassword(sample);
        check(PasswordUtil.verifyPassword(sample, hash), "Password round trip");
        check(!PasswordUtil.verifyPassword(sample + "x", hash), "Password mismatch");
        System.out.println(passed + " checks passed");
    }
}
