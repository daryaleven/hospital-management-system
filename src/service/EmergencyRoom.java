package service;

import model.Patient;

/**
 * Manages ER Triage using a custom Max-Heap Priority Queue.
 * Ensures highest severity patients are treated first.
 * * Time Complexity Analysis:
 * - Admit Patient (Insert): O(log n) -> due to 'swim' operation
 * - Treat Patient (Extract Max): O(log n) -> due to 'sink' operation
 * - Peek (Get Max): O(1)
 */
public class EmergencyRoom {

    // Inner class to hold patient and severity
    private class ERPatient {
        Patient patient;
        int severity;

        public ERPatient(Patient p, int s) {
            this.patient = p;
            this.severity = s;
        }
    }

    private ERPatient[] heap;
    private int size;
    private int capacity = 100;

    public EmergencyRoom() {
        heap = new ERPatient[capacity];
        size = 0;
    }

    /**
     * Admits a patient based on severity level.
     * Complexity: O(log n)
     */
    public void admitPatient(Patient p, int severity) {
        if (size >= capacity) {
            System.out.println("ER Queue is full.");
            return;
        }
        
        ERPatient node = new ERPatient(p, severity);
        heap[size] = node;
        swim(size); // Heapify Up 
        size++;
        
        System.out.println("Admitted to ER: " + p.getName() + " (Severity: " + severity + ")");
    }

    /**
     * Treats the patient with the highest severity.
     * Complexity: O(log n)
     */
    public void treatNextPatient() {
        if (size == 0) {
            System.out.println("Emergency Room is empty.");
            return;
        }

        ERPatient max = heap[0]; // Root is always max severity
        System.out.println("Treating Patient: " + max.patient.getName() + " (Severity: " + max.severity + ")");

        // Move last element to root and sink down
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;
        
        sink(0); // Heapify Down
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Heap Helper Methods 

    private void swim(int k) {
        while (k > 0 && heap[(k - 1) / 2].severity < heap[k].severity) {
            swap((k - 1) / 2, k);
            k = (k - 1) / 2;
        }
    }

    private void sink(int k) {
        while (2 * k + 1 < size) {
            int j = 2 * k + 1;
            if (j < size - 1 && heap[j].severity < heap[j + 1].severity) j++;
            if (heap[k].severity >= heap[j].severity) break;
            swap(k, j);
            k = j;
        }
    }

    private void swap(int i, int j) {
        ERPatient temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}