public class ExamPreparation extends PlanItem {

    private String course;

    public ExamPreparation(String title, String course, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
        this.course = course;
    }

    @Override
    public int calculateUrgency() {
        if (completed) return 0;
        return (20 - daysUntil) + (estimatedHours * 2);
    }

    @Override
    public String getDetails() {
        return "Exam Prep: " + title +
                " | Course: " + course +
                " | Days Left: " + daysUntil +
                " | Study Hours: " + estimatedHours +
                " | Urgency: " + calculateUrgency() +
                " | Completed: " + completed;
    }
}