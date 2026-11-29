
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class AttendanceSystem {

    static Scanner sc = new Scanner(System.in);

    // Store student details
    static LinkedHashMap<Integer, Student> students =
            new LinkedHashMap<>();

    // Store attendance date-wise
    static LinkedHashMap<String, LinkedHashMap<Integer, String>> attendance =
            new LinkedHashMap<>();

    // Student Class
    static class Student {

        int id;
        String name;
        LocalDate dob;

        Student(int id, String name, LocalDate dob) {
            this.id = id;
            this.name = name;
            this.dob = dob;
        }

        void displayStudent() {
            System.out.println(
                "ID: " + id +
                " | Name: " + name +
                " | DOB: " + dob
            );
        }
    }

    // 1. Add Student
    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id;

        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Student ID!");
            return;
        }

        if (students.containsKey(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
        String dobInput = sc.nextLine();

        LocalDate dob;

        try {
            dob = LocalDate.parse(dobInput);

            if (dob.isAfter(LocalDate.now())) {
                System.out.println("DOB cannot be in the future!");
                return;
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid Date of Birth!");
            return;
        }

        students.put(id, new Student(id, name, dob));

        System.out.println("Student added successfully!");
    }

    // 2. Display Students
    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\n----- STUDENT DETAILS -----");

        for (Student s : students.values()) {
            s.displayStudent();
        }
    }

    // 3. Mark Attendance
    static void markAttendance() {

        if (students.isEmpty()) {
            System.out.println("Please add students first!");
            return;
        }

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        try {
            LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date!");
            return;
        }

        LinkedHashMap<Integer, String> records =
                attendance.computeIfAbsent(
                    date, k -> new LinkedHashMap<>());

        System.out.println("\nP = Present");
        System.out.println("A = Absent");

        for (Student s : students.values()) {

            System.out.print(
                s.name + " (ID: " + s.id + "): ");

            String status = sc.nextLine().trim().toUpperCase();

            while (!status.equals("P") && !status.equals("A")) {

                System.out.print("Enter only P or A: ");
                status = sc.nextLine().trim().toUpperCase();
            }

            records.put(s.id, status);
        }

        System.out.println("Attendance marked successfully!");
    }

    // 4. View Daily Attendance
    static void viewAttendance() {

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        LinkedHashMap<Integer, String> records =
                attendance.get(date);

        if (records == null) {
            System.out.println("No attendance records found!");
            return;
        }

        System.out.println("\n----- DAILY ATTENDANCE -----");
        System.out.println("Date: " + date);

        for (Map.Entry<Integer, String> entry :
                records.entrySet()) {

            Student s = students.get(entry.getKey());

            if (s != null) {
                System.out.println(
                    "ID: " + s.id +
                    " | Name: " + s.name +
                    " | DOB: " + s.dob +
                    " | Status: " + entry.getValue()
                );
            }
        }
    }

    // 5. Attendance Summary
    static void attendanceSummary() {

        System.out.print("Enter Student ID: ");
        int id;

        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Student ID!");
            return;
        }

        Student s = students.get(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        int present = 0;
        int absent = 0;

        for (LinkedHashMap<Integer, String> records :
                attendance.values()) {

            String status = records.get(id);

            if ("P".equals(status)) {
                present++;
            } else if ("A".equals(status)) {
                absent++;
            }
        }

        int total = present + absent;

        double percentage = 0;

        if (total > 0) {
            percentage = (present * 100.0) / total;
        }

        System.out.println("\n----- ATTENDANCE SUMMARY -----");
        System.out.println("Student ID: " + s.id);
        System.out.println("Student Name: " + s.name);
        System.out.println("Date of Birth: " + s.dob);
        System.out.println("Present Days: " + present);
        System.out.println("Absent Days: " + absent);
        System.out.println("Total Days: " + total);

        System.out.printf(
            "Attendance Percentage: %.2f%%\n",
            percentage
        );
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n======================================");
            System.out.println(" STUDENT ATTENDANCE MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Daily Attendance");
            System.out.println("5. Attendance Summary");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    markAttendance();
                    break;

                case 4:
                    viewAttendance();
                    break;

                case 5:
                    attendanceSummary();
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using Student Attendance System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
