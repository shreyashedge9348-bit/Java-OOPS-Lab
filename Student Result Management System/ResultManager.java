public class ResultManager {
    private Student[] students;
    private int studentCount;
    private Result result;

    public ResultManager() {
        students = new Student[100];
        studentCount = 0;
        result = new Result();
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (!student.hasAllMarks()) {
            throw new IllegalArgumentException("Enter all four subject marks before adding the student.");
        }
        if (studentCount >= students.length) {
            throw new IllegalArgumentException("Student limit of 100 reached.");
        }
        if (searchByRollNo(student.getRollNo()) != null) {
            throw new IllegalArgumentException("Roll number already exists.");
        }

        students[studentCount++] = student;
    }

    public Student searchByRollNo(int rollNo) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getRollNo() == rollNo) {
                return students[i];
            }
        }
        return null;
    }

    public Student searchByName(String name) {
        if (name == null) return null;

        for (int i = 0; i < studentCount; i++) {
            if (students[i].getName().equalsIgnoreCase(name.trim())) {
                return students[i];
            }
        }
        return null;
    }

    public void displayStudents() {
        if (studentCount == 0) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf("%-10s %-22s %-18s %-12s %-10s%n",
                "Roll No", "Name", "Course", "Total", "Percent");
        System.out.println("--------------------------------------------------------------------------");

        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            System.out.printf("%-10d %-22s %-18s %-12d %-9.2f%%%n",
                    s.getRollNo(), s.getName(), s.getCourse(),
                    result.calculateTotal(s), result.calculatePercentage(s));
        }
    }

    public void displayTopper() {
        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        Student topper = students[0];
        for (int i = 1; i < studentCount; i++) {
            if (result.calculateTotal(students[i]) > result.calculateTotal(topper)) {
                topper = students[i];
            }
        }

        System.out.println("Class Topper: " + topper.getName());
        System.out.println("Roll Number: " + topper.getRollNo());
        System.out.println("Total Marks: " + result.calculateTotal(topper) + "/400");
        System.out.printf("Percentage: %.2f%%%n", result.calculatePercentage(topper));
    }

    public void displayFailedStudents() {
        boolean found = false;

        for (int i = 0; i < studentCount; i++) {
            if (!result.isPass(students[i])) {
                System.out.println(students[i].getRollNo() + " - " + students[i].getName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No failed students.");
        }
    }

    public void displaySubjectAverage(Subject[] subjects) {
        if (studentCount == 0) {
            System.out.println("No students available.");
            return;
        }

        for (Subject subject : subjects) {
            int total = 0;

            for (int i = 0; i < studentCount; i++) {
                for (int j = 0; j < students[i].getMarkCount(); j++) {
                    Marks mark = students[i].getMarks(j);
                    if (mark.getSubject().getSubjectId() == subject.getSubjectId()) {
                        total += mark.getMarksObtained();
                    }
                }
            }

            System.out.printf("%-25s Average: %.2f%n",
                    subject.getSubjectName(), (double) total / studentCount);
        }
    }

    public void sortByRollNo() {
        for (int i = 0; i < studentCount - 1; i++) {
            for (int j = 0; j < studentCount - i - 1; j++) {
                if (students[j].getRollNo() > students[j + 1].getRollNo()) {
                    swap(j, j + 1);
                }
            }
        }
        System.out.println("Students sorted by roll number.");
        displayStudents();
    }

    public void sortByName() {
        for (int i = 0; i < studentCount - 1; i++) {
            for (int j = 0; j < studentCount - i - 1; j++) {
                if (students[j].getName().compareToIgnoreCase(students[j + 1].getName()) > 0) {
                    swap(j, j + 1);
                }
            }
        }
        System.out.println("Students sorted by name.");
        displayStudents();
    }

    private void swap(int first, int second) {
        Student temp = students[first];
        students[first] = students[second];
        students[second] = temp;
    }

    public int getRank(Student student) {
        if (student == null || searchByRollNo(student.getRollNo()) == null) {
            throw new IllegalArgumentException("Student is not registered.");
        }

        int rank = 1;
        int studentTotal = result.calculateTotal(student);

        for (int i = 0; i < studentCount; i++) {
            if (result.calculateTotal(students[i]) > studentTotal) {
                rank++;
            }
        }
        return rank;
    }

    public int getStudentCount() {
        return studentCount;
    }
}
