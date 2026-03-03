public class ClubEvent extends PlanItem {
    private String location;
    public ClubEvent(String title, String location, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
        this.location = location;
    }

    @Override
    public int calculateUrgency() {
        if (completed) return 0;
        return 5 - daysUntil; // events usually less urgent than exams
    }

    @Override
    public String getDetails() {
        return "Club Event: " + title +
                " | Location: " + location +
                " | Days Left: " + daysUntil +
                " | Duration: " + estimatedHours +
                " | Urgency: " + calculateUrgency() +
                " | Completed: " + completed;
    }
}