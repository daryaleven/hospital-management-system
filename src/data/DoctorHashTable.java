package data;

import model.Doctor;
import util.StudentIDConfig;

/**
 * Manages doctor records using a custom Hash Table implementation.
 * Collision Resolution: Linear Probing.
 * * Time Complexity Analysis:
 * - Insert: Average O(1), Worst Case O(n) (during resize)
 * - Search: Average O(1), Worst Case O(n)
 * - Delete: Average O(1)
 */
public class DoctorHashTable {

    private Doctor[] table;
    private int[] keys; // Stores hashed IDs to handle collisions
    private int capacity = 101;
    private int size = 0;

    public DoctorHashTable() {
        table = new Doctor[capacity];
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
     * Adds a doctor to the hash table.
     * Complexity: O(1)
     */
    public void addDoctor(Doctor doctor) {
        if (size >= capacity / 2) {
            resize();
        }

        int id = doctor.getDoctorId();
        int saltedKey = StudentIDConfig.applyHashSalt(id);
        int index = hash(saltedKey);

        // Linear Probing collision resolution
        while (keys[index] != -1 && keys[index] != saltedKey) {
            index = (index + 1) % capacity;
        }

        table[index] = doctor;
        keys[index] = saltedKey;
        size++;
    }

    /**
     * Retrieves a doctor by ID in O(1) time.
     */
    public Doctor getDoctorById(int doctorId) {
        int saltedKey = StudentIDConfig.applyHashSalt(doctorId);
        int index = hash(saltedKey);
        int startProbe = index;

        while (keys[index] != -1) {
            if (keys[index] == saltedKey) {
                return table[index];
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
        Doctor[] oldTable = table;

        table = new Doctor[newCapacity];
        keys = new int[newCapacity];
        capacity = newCapacity;
        size = 0;

        for (int i = 0; i < newCapacity; i++) keys[i] = -1;

        for (Doctor d : oldTable) {
            if (d != null) addDoctor(d);
        }
    }

    /**
     * Prints all registered doctors.
     * Complexity: O(n)
     */
    public void printAllDoctors() {
        boolean found = false;
        for (Doctor d : table) {
            if (d != null) {
                System.out.println(d);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No doctors registered.");
        }
    }
}