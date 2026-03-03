public abstract class PlanItem {
    protected String title;
    protected int daysUntil;      // Days until activity
    protected int estimatedHours; // Estimated time required
    protected boolean completed;

    public PlanItem(String title, int daysUntil, int estimatedHours) {
        this.title = title;
        this.daysUntil = daysUntil;
        this.estimatedHours = estimatedHours;
        this.completed = false;
    }

    //Marks the task as completed
    public void markCompleted() {
        this.completed = true;
    }

    //Returns true if the task is completed
    public boolean isCompleted() {
        return completed;
    }

    //The estimated numbers of hours
    public int getEstimatedHours() {
        return estimatedHours;
    }

    //How many days are left
    public int getDaysUntil() {
        return daysUntil;
    }

    //Default urgency calculation (can be overridden)
    public int calculateUrgency() {
        if (completed) return 0;
        return 10 - daysUntil; // basic formula
    }

    //Forces subclasses to provide detailed task information
    public abstract String getDetails();
}