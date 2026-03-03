public class Assignment extends PlanItem {

    private String subject;

    public Assignment(String title, String subject, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
        this.subject = subject;
    }

    //Calculates how urgent the assignment is    @Override
    public int calculateUrgency() {
        if (completed) return 0;
        return (15 - daysUntil) + estimatedHours; // more urgent if more work
    }

    //Full information about assignment
    @Override
    public String getDetails() {
        return "Assignment: " + title +
                " | Subject: " + subject +
                " | Days Left: " + daysUntil +
                " | Estimated Hours: " + estimatedHours +
                " | Urgency: " + calculateUrgency() +
                " | Completed: " + completed;
    }
}