package service;

import model.Department;

/**
 * Represents the hospital hierarchy using a General Tree structure.
 * Manages departments using a Linked List implementation.
 */
public class HospitalDirectory {

    private String hospitalName;
    
    // Head of the linked list of departments
    private DepartmentNode head;

    // Inner class for the linked list node
    private class DepartmentNode {
        Department department;
        DepartmentNode next;

        public DepartmentNode(Department department) {
            this.department = department;
            this.next = null;
        }
    }

    public HospitalDirectory(String hospitalName) {
        this.hospitalName = hospitalName;
        this.head = null;
    }

    /**
     * Adds a department to the hospital directory.
     */
    public void addDepartment(Department department) {
        DepartmentNode newNode = new DepartmentNode(department);
        
        if (head == null) {
            head = newNode;
        } else {
            DepartmentNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    /**
     * Prints full hospital hierarchy.
     * Traverses the list and delegates doctor printing to each department.
     */
    public void printStructure() {
        System.out.println("Hospital: " + hospitalName);
        
        DepartmentNode current = head;
        while (current != null) {
            System.out.println(" └─ Department: " + current.department.getName());
            
            // Calls the print method inside Department class
            current.department.printDoctors();
            
            current = current.next;
        }
    }
}