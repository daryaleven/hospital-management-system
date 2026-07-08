package model;

/**
 * Represents a hospital department containing doctors.
 * Uses a Linked List to maintain the hierarchy.
 * * Time Complexity Analysis:
 * - Add Doctor: O(n) -> Traverses to the end of the list
 * - Print Doctors: O(n) -> Traverses the full list
 */
public class Department {

    private String name;
    private DoctorNode head; // Head of the list

    private class DoctorNode {
        Doctor doctor;
        DoctorNode next;

        public DoctorNode(Doctor doctor) {
            this.doctor = doctor;
            this.next = null;
        }
    }

    public Department(String name) {
        this.name = name;
        this.head = null;
    }
    /**
     * Adds a doctor to the department's list.
     * Complexity: O(n)
     */
    public void addDoctor(Doctor doctor) {
        DoctorNode newNode = new DoctorNode(doctor);

        if (head == null) {
            head = newNode;
        } else {
            // Traverse to find the last node
            DoctorNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public String getName() {
        return name;
    }

    /**
     * Prints the list of doctors in this department.
     * Complexity: O(n)
     */
    public void printDoctors() {
        if (head == null) {
            System.out.println("  - No doctors.");
            return;
        }

        DoctorNode current = head;
        while (current != null) {
            System.out.println("  - " + current.doctor);
            current = current.next;
        }
    }
}