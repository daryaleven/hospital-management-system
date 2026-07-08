package model;

import java.time.LocalDateTime;

/**
 * Represents a single hospital visit record of a patient.
 * Acts as the data payload stored inside the Patient's medical history nodes.
 * * * Time Complexity Analysis:
 * - Creation (Constructor): O(1) -> Simple variable assignments 
 * - Display (toString): O(1) -> Constant time string formatting
 */
public class VisitRecord {

    private String departmentName;
    private String doctorName;
    private String diagnosis;
    private LocalDateTime visitTime;

    public VisitRecord(String departmentName, String doctorName, String diagnosis) {
        this.departmentName = departmentName;
        this.doctorName = doctorName;
        this.diagnosis = diagnosis;
        this.visitTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "[" + visitTime + "] "
                + departmentName + " - "
                + doctorName + " | Diagnosis: "
                + diagnosis;
    }
}
