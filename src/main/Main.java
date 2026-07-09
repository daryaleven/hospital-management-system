package main;

import data.DoctorHashTable;
import data.PatientHashTable;
import data.PatientNameBST;
import java.util.Scanner;
import model.*;
import service.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PatientHashTable patientTable = new PatientHashTable();
        PatientNameBST patientNameBST = new PatientNameBST();
        EmergencyRoom emergencyRoom = new EmergencyRoom();
        UndoManager undoManager = new UndoManager();
        DoctorHashTable doctorTable = new DoctorHashTable();

        HospitalDirectory hospital = new HospitalDirectory("City Hospital");
        Department cardio = new Department("Cardiology");

        Doctor drAli = new Doctor(101, "Dr. Mehmet", "Cardiology");

        doctorTable.addDoctor(drAli);

        cardio.addDoctor(drAli);
        hospital.addDepartment(cardio);

        int choice;

        do {
            System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient by ID");
            System.out.println("3. Search Patient by Name");
            System.out.println("4. Add Patient to Doctor Queue");
            System.out.println("5. Call Next Patient (Doctor)");
            System.out.println("6. ER Check-in");
            System.out.println("7. Treat Next ER Patient");
            System.out.println("8. Undo Last Action");
            System.out.println("9. Show Hospital Structure");
            System.out.println("10. Show Patient Medical History");
            System.out.println("11. Search Doctor");
            System.out.println("12. List All Doctors");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                choice = -1;
            }

            switch (choice) {

                case 1 -> {
                    System.out.print("Patient ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    Patient patient = new Patient(id, name, age);
                    patientTable.addPatient(patient);
                    patientNameBST.insert(patient);

                    undoManager.addAction("Registered Patient: " + name);
                    System.out.println("Patient registered successfully.");
                }

                case 2 -> {
                    System.out.print("Enter Patient ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    Patient p = patientTable.getPatientById(id);
                    System.out.println(p != null ? p : "Patient not found.");
                }

                case 3 -> {
                    System.out.print("Enter Patient Name: ");
                    String name = scanner.nextLine();
                    Patient p = patientNameBST.searchByName(name);
                    System.out.println(p != null ? p : "Patient not found.");
                }

                case 4 -> {
                    System.out.print("Patient ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Patient p = patientTable.getPatientById(id);
                    if (p != null) {
                        drAli.addPatientToQueue(p);
                        undoManager.addAction("Added to Queue: " + p.getName());
                    } else {
                        System.out.println("Patient not found.");
                    }
                }

                case 5 -> {
                    Patient p = drAli.callNextPatient();
                    if (p != null) {
                        VisitRecord record = new VisitRecord(
                                drAli.getDepartment(),
                                drAli.getName(),
                                "Routine Check-up");
                        p.addVisit(record);
                        System.out.println("Examination complete for: " + p.getName());
                    }
                }

                case 6 -> {
                    System.out.print("Patient ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Patient p = patientTable.getPatientById(id);
                    if (p != null) {
                        System.out.print("Severity (1-10): ");
                        int severity = scanner.nextInt();
                        scanner.nextLine();

                        emergencyRoom.admitPatient(p, severity);
                        undoManager.addAction("ER Admission: " + p.getName());
                    } else {
                        System.out.println("Patient not found.");
                    }
                }

                case 7 -> {
                    emergencyRoom.treatNextPatient();
                }

                case 8 -> {
                    String action = undoManager.undoLastAction();
                    System.out.println("Undo performed: " + action);
                }

                case 9 -> hospital.printStructure();

                case 10 -> {
                    System.out.print("Patient ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Patient p = patientTable.getPatientById(id);
                    if (p != null) {
                        p.printMedicalHistory();
                    } else {
                        System.out.println("Patient not found.");
                    }
                }
                case 11 -> {
                    System.out.print("Doctor ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Doctor d = doctorTable.getDoctorById(id);

                    if (d != null) {
                        System.out.println(d);
                    } else {
                        System.out.println("Doctor not found.");
                    }
                }

                case 12 -> {
                    doctorTable.printAllDoctors();
                }

                case 0 -> System.out.println("System shutting down...");

                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        scanner.close();
    }
}