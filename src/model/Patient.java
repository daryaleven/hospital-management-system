package model;

/**
 * Patient entity in the hospital system.
 * Each patient has a unique ID and a medical history stored
 * as a custom Linked List to preserve visit order.
 * * Time Complexity Analysis:
 * - Add Visit Record: O(n) -> Traverses to the end of the list
 * - Print Medical History: O(n) -> Traverses the full list
 */
public class Patient {

    private int patientId;
    private String name;
    private int age;

    // Head of the linked list (formerly LinkedList object)
    private HistoryNode medicalHistory;

    /**
     * Inner class representing a node in the medical history list.
     * Replaces the functionality of the standard LinkedList node.
     */
    private class HistoryNode {
        VisitRecord record;
        HistoryNode next;

        public HistoryNode(VisitRecord record) {
            this.record = record;
            this.next = null;
        }
    }

    public Patient(int patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.medicalHistory = null; // List is initially empty
    }

    /**
     * Adds a new visit record to the patient's medical history.
     * Manually traverses to the end of the list to append the record.
     * Complexity: O(n)
     */
    public void addVisit(VisitRecord record) {
        HistoryNode newNode = new HistoryNode(record);

        if (medicalHistory == null) {
            medicalHistory = newNode;
        } else {
            // Traverse to the last node
            HistoryNode current = medicalHistory;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    /**
     * Prints full medical history to console.
     * Iterates through the linked list.
     * Complexity: O(n)
     */
    public void printMedicalHistory() {
        if (medicalHistory == null) {
            System.out.println("No medical history found.");
            return;
        }

        HistoryNode current = medicalHistory;
        while (current != null) {
            System.out.println(current.record);
            current = current.next;
        }
    }

    @Override
    public String toString() {
        // Kept exactly as requested
        return "Patient ID: " + patientId +
                ", Name: " + name +
                ", Age: " + age;
    }
}