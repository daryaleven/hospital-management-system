package util;

/**
 * Stores student-specific configuration.
 * Student ID is used as a hash salt to ensure uniqueness.
 */
public class StudentIDConfig {

    public static final int STUDENT_ID = 220315089;

    /**
     * Applies a simple hash salt using student ID.
     */
    public static int applyHashSalt(int originalId) {
        return originalId ^ STUDENT_ID; // XOR for uniqueness
    }
}
