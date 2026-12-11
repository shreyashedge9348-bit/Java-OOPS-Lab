public class Marks {
    private Subject subject;
    private int marksObtained;

    public Marks(Subject subject, int marksObtained) {
        if (subject == null) {
            throw new IllegalArgumentException("Subject cannot be null.");
        }
        if (marksObtained < 0 || marksObtained > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }

        this.subject = subject;
        this.marksObtained = marksObtained;
    }

    public Subject getSubject() {
        return subject;
    }

    public int getMarksObtained() {
        return marksObtained;
    }
}
