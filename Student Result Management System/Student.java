public class Student extends Person {
    private int rollNo;
    private String course;
    private Marks[] marks;
    private int markCount;

    public Student(int rollNo, String name, String course) {
        super(name);

        if (rollNo <= 0) {
            throw new IllegalArgumentException("Roll number must be positive.");
        }
        if (course == null || course.trim().isEmpty()) {
            throw new IllegalArgumentException("Course cannot be empty.");
        }

        this.rollNo = rollNo;
        this.course = course.trim();
        this.marks = new Marks[4];
        this.markCount = 0;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getCourse() {
        return course;
    }

    public void addMarks(Marks mark) {
        if (mark == null) {
            throw new IllegalArgumentException("Marks entry cannot be null.");
        }
        if (markCount >= marks.length) {
            throw new IllegalArgumentException("All subject marks have already been entered.");
        }
        marks[markCount++] = mark;
    }

    public Marks getMarks(int index) {
        if (index < 0 || index >= markCount) {
            throw new IndexOutOfBoundsException("Invalid marks index.");
        }
        return marks[index];
    }

    public int getMarkCount() {
        return markCount;
    }

    public boolean hasAllMarks() {
        return markCount == marks.length;
    }
}
