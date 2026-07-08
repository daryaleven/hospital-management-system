package model;

/**
 * Represents a doctor managing a waiting line.
 * Implements a Manual Queue (FIFO) using Linked List Nodes.
 * * Time Complexity Analysis:
 * - Enqueue (Add): O(1) -> We use a 'rear' pointer
 * - Dequeue (Call Next): O(1) -> We use a 'front' pointer
 */
public class Doctor {

    private int doctorId;
    private String name;
    private String department;

    // Queue pointers for the waiting line
    private QueueNode front;
    private QueueNode rear;

    // Inner class for the queue node
    private class QueueNode {
        Patient patient;
        QueueNode next;

        public QueueNode(Patient patient) {
            this.patient = patient;
            this.next = null;
        }
    }

    public Doctor(int doctorId, String name, String department) {
        this.doctorId = doctorId;
        this.name = name;
        this.department = department;
        this.front = null;
        this.rear = null;
    }

    /**
     * Adds a patient to the doctor's waiting line (Enqueue).
     * Complexity: O(1)
     */
    public void addPatientToQueue(Patient patient) {
        QueueNode newNode = new QueueNode(patient);
        
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println("Patient " + patient.getName() + " added to waiting line.");
    }

    /**
     * Calls the next patient in line (Dequeue).
     * Complexity: O(1)
     */
    public Patient callNextPatient() {
        if (front == null) {
            System.out.println("Waiting line is empty.");
            return null;
        }

        Patient patient = front.patient;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        return patient;
    }

    public boolean isQueueEmpty() {
        return front == null;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }
    
    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Doctor ID: " + doctorId + 
               ", Name: " + name + 
               ", Department: " + department;
    }
}