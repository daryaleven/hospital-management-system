package data;

import model.Patient;

/**
 * Binary Search Tree (BST) for storing patients alphabetically.
 * * Time Complexity Analysis:
 * - Insert: Average O(log n), Worst Case O(n) (if skewed)
 * - Search: Average O(log n), Worst Case O(n)
 * - Traversal: O(n)
 */
public class PatientNameBST {

    private class Node {
        Patient patient;
        Node left, right;

        Node(Patient patient) {
            this.patient = patient;
        }
    }

    private Node root;

    /**
     * Inserts a patient into the BST based on name.
     * Complexity: O(log n) on average
     */
    public void insert(Patient patient) {
        root = insertRecursive(root, patient);
    }

    private Node insertRecursive(Node current, Patient patient) {
        if (current == null) {
            return new Node(patient);
        }

        int cmp = patient.getName().compareToIgnoreCase(current.patient.getName());

        if (cmp < 0) {
            current.left = insertRecursive(current.left, patient);
        } else {
            current.right = insertRecursive(current.right, patient);
        }

        return current;
    }

    /**
     * Searches for a patient by name.
     * Complexity: O(log n) on average
     */
    public Patient searchByName(String name) {
        return searchRecursive(root, name);
    }

    private Patient searchRecursive(Node current, String name) {
        if (current == null) {
            return null;
        }

        int cmp = name.compareToIgnoreCase(current.patient.getName());

        if (cmp == 0) {
            return current.patient;
        } else if (cmp < 0) {
            return searchRecursive(current.left, name);
        } else {
            return searchRecursive(current.right, name);
        }
    }

    /**
     * In-order traversal to print patients alphabetically.
     */
    public void printAlphabetical() {
        inOrder(root);
    }

    private void inOrder(Node node) {
        if (node == null) return;

        inOrder(node.left);
        System.out.println(node.patient);
        inOrder(node.right);
    }
}
