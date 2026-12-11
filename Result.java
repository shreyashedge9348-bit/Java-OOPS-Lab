public class Result implements ResultOperations {
    private static final int PASS_MARKS = 40;

    @Override
    public int calculateTotal(Student student) {
        ensureCompleteMarks(student);

        int total = 0;
        for (int i = 0; i < student.getMarkCount(); i++) {
            total += student.getMarks(i).getMarksObtained();
        }
        return total;
    }

    @Override
    public double calculatePercentage(Student student) {
        ensureCompleteMarks(student);
        int maximumMarks = student.getMarkCount() * 100;
        return (double) calculateTotal(student) / maximumMarks * 100.0;
    }

    @Override
    public String calculateGrade(Student student) {
        if (!isPass(student)) {
            return "F";
        }

        double percentage = calculatePercentage(student);

        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        return "D";
    }

    @Override
    public boolean isPass(Student student) {
        ensureCompleteMarks(student);

        for (int i = 0; i < student.getMarkCount(); i++) {
            if (student.getMarks(i).getMarksObtained() < PASS_MARKS) {
                return false;
            }
        }
        return true;
    }

    private void ensureCompleteMarks(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (!student.hasAllMarks()) {
            throw new IllegalArgumentException("All four subject marks must be entered first.");
        }
    }
}
