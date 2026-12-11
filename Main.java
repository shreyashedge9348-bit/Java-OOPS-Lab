import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        ResultManager manager = new ResultManager();
        Result result = new Result();

        Subject[] subjects = {
            new Subject(1, "Java"),
            new Subject(2, "DBMS"),
            new Subject(3, "Computer Organization"),
            new Subject(4, "Computer Networks")
        };

        int choice = 0;

        do {
            printMenu();
            try {
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(SCANNER.nextLine().trim());

                switch (choice) {
                    case 1:
                        addStudent(manager, subjects);
                        break;
                    case 2:
                        manager.displayStudents();
                        break;
                    case 3:
                        searchStudent(manager);
                        break;
                    case 4:
                        calculateResult(manager, result);
                        break;
                    case 5:
                        manager.displayTopper();
                        break;
                    case 6:
                        manager.displaySubjectAverage(subjects);
                        break;
                    case 7:
                        manager.displayFailedStudents();
                        break;
                    case 8:
                        sortStudents(manager);
                        break;
                    case 9:
                        System.out.println("Thank you for using Student Result Management System!");
                        break;
                    default:
                        System.out.println("Invalid choice. Select a number from 1 to 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();
        } while (choice != 9);

        SCANNER.close();
    }

    private static void printMenu() {
        System.out.println("==========================================");
        System.out.println("       STUDENT RESULT MANAGEMENT");
        System.out.println("==========================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Calculate Result");
        System.out.println("5. Display Class Topper");
        System.out.println("6. Subject-wise Average");
        System.out.println("7. Display Failed Students");
        System.out.println("8. Sort Students");
        System.out.println("9. Exit");
    }

    private static void addStudent(ResultManager manager, Subject[] subjects) {
        try {
            System.out.print("Enter roll number: ");
            int rollNo = Integer.parseInt(SCANNER.nextLine().trim());

            System.out.print("Enter student name: ");
            String name = SCANNER.nextLine();

            System.out.print("Enter course: ");
            String course = SCANNER.nextLine();

            Student student = new Student(rollNo, name, course);

            for (Subject subject : subjects) {
                while (true) {
                    try {
                        System.out.print("Enter marks in " + subject.getSubjectName() + " (0-100): ");
                        int marks = Integer.parseInt(SCANNER.nextLine().trim());
                        student.addMarks(new Marks(subject, marks));
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter marks as a whole number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage() + " Try again.");
                    }
                }
            }

            manager.addStudent(student);
            System.out.println("Student added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Roll number must be a whole number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add student: " + e.getMessage());
        }
    }

    private static void searchStudent(ResultManager manager) {
        System.out.println("1. Search by roll number");
        System.out.println("2. Search by name");
        System.out.print("Choose search type: ");

        String option = SCANNER.nextLine().trim();
        Student student = null;

        if ("1".equals(option)) {
            System.out.print("Enter roll number: ");
            try {
                int rollNo = Integer.parseInt(SCANNER.nextLine().trim());
                student = manager.searchByRollNo(rollNo);
            } catch (NumberFormatException e) {
                System.out.println("Roll number must be numeric.");
                return;
            }
        } else if ("2".equals(option)) {
            System.out.print("Enter exact student name: ");
            student = manager.searchByName(SCANNER.nextLine());
        } else {
            System.out.println("Invalid search option.");
            return;
        }

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Student found:");
            System.out.println("Roll Number: " + student.getRollNo());
            System.out.println("Name: " + student.getName());
            System.out.println("Course: " + student.getCourse());
        }
    }

    private static void calculateResult(ResultManager manager, Result result) {
        System.out.print("Enter roll number: ");

        try {
            int rollNo = Integer.parseInt(SCANNER.nextLine().trim());
            Student student = manager.searchByRollNo(rollNo);

            if (student == null) {
                System.out.println("Student not found.");
                return;
            }

            System.out.println("\n------------- STUDENT RESULT -------------");
            System.out.println("Name       : " + student.getName());
            System.out.println("Roll Number: " + student.getRollNo());
            System.out.println("Course     : " + student.getCourse());

            for (int i = 0; i < student.getMarkCount(); i++) {
                Marks mark = student.getMarks(i);
                System.out.printf("%-24s : %d/100%n",
                        mark.getSubject().getSubjectName(), mark.getMarksObtained());
            }

            System.out.println("------------------------------------------");
            System.out.println("Total      : " + result.calculateTotal(student) + "/400");
            System.out.printf("Percentage : %.2f%%%n", result.calculatePercentage(student));
            System.out.println("Grade      : " + result.calculateGrade(student));
            System.out.println("Status     : " + (result.isPass(student) ? "PASS" : "FAIL"));
            System.out.println("Rank       : " + manager.getRank(student));
            System.out.println("------------------------------------------");
        } catch (NumberFormatException e) {
            System.out.println("Roll number must be numeric.");
        }
    }

    private static void sortStudents(ResultManager manager) {
        System.out.println("1. Sort by roll number");
        System.out.println("2. Sort by name");
        System.out.print("Choose sorting option: ");

        String option = SCANNER.nextLine().trim();

        if ("1".equals(option)) {
            manager.sortByRollNo();
        } else if ("2".equals(option)) {
            manager.sortByName();
        } else {
            System.out.println("Invalid sorting option.");
        }
    }
}
