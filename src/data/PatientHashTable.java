package data;

import model.Patient;
import util.StudentIDConfig;

/**
 * Manages patient records using a custom Hash Table implementation.
 * Collision Resolution: Linear Probing.    
 * * Time Complexity Analysis:
 * - Insert: Average O(1), Worst Case O(n) (during resize)
 * - Search: Average O(1), Worst Case O(n)
 * - Delete: Average O(1)
 */
public class PatientHashTable {

    private Patient[] table;
    private int[] keys; // Stores hashed IDs to handle collisions
    private int capacity = 101; 
    private int size = 0;

    public PatientHashTable() {
        table = new Patient[capacity];
        keys = new int[capacity];
        // Initialize keys with -1 to indicate empty slots
        for (int i = 0; i < capacity; i++) {
            keys[i] = -1;
        }
    }

    private int hash(int key) {
        return Math.abs(key % capacity);
    }

    /**
     * Adds a patient to the hash table.
     * Complexity: O(1)
     */
    public void addPatient(Patient patient) {
        if (size >= capacity / 2) {
            resize();
        }

        int id = patient.getPatientId();
        int saltedKey = StudentIDConfig.applyHashSalt(id);
        int index = hash(saltedKey);

        // Linear Probing: Find next available slot
        while (keys[index] != -1 && keys[index] != saltedKey) {
            index = (index + 1) % capacity;
        }

        table[index] = patient;
        keys[index] = saltedKey;
        size++;
    }

    /**
     * Retrieves a patient by ID in O(1) time.
     */
    public Patient getPatientById(int patientId) {
        int saltedKey = StudentIDConfig.applyHashSalt(patientId);
        int index = hash(saltedKey);
        int startProbe = index;

        while (keys[index] != -1) {
            if (keys[index] == saltedKey) {
                return table[index];
            }
            index = (index + 1) % capacity;
            // Avoid infinite loop if full
            if (index == startProbe) break;
        }
        return null;
    }

    /**
     * Removes a patient (used for Undo functionality).
     * Complexity: O(1)
     */
    public Patient removePatient(int patientId) {
        int saltedKey = StudentIDConfig.applyHashSalt(patientId);
        int index = hash(saltedKey);
        int startProbe = index;

        while (keys[index] != -1) {
            if (keys[index] == saltedKey) {
                Patient removed = table[index];
                
                keys[index] = -1; 
                table[index] = null;
                size--;
                return removed;
            }
            index = (index + 1) % capacity;
            if (index == startProbe) break;
        }
        return null;
    }
    
    /**
     * Doubles table capacity to maintain O(1) lookup performance.
     * Rehashes all elements since capacity has changed.
     * Complexity: O(n)
     */
    private void resize() {
        int newCapacity = capacity * 2;
        Patient[] oldTable = table;
        
        table = new Patient[newCapacity];
        keys = new int[newCapacity];
        capacity = newCapacity;
        size = 0;

        for (int i = 0; i < newCapacity; i++) keys[i] = -1;

        for (Patient p : oldTable) {
            if (p != null) addPatient(p);
        }
    }

    /**
     * Prints all registered patients.
     * Complexity: O(n)
     */
    public void printAllPatients() {
        boolean found = false;
        for (Patient p : table) {
            if (p != null) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No patients registered.");
        }
    }
}