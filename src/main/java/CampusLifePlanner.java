import java.util.ArrayList;

public class CampusLifePlanner {

    public static void main(String[] args) {

        ArrayList<PlanItem> items = new ArrayList<>();

        //Create mix of different plan item types
        items.add(new Assignment("Math Homework", "Calculus", 3, 5));
        items.add(new ExamPreparation("Midterm Study", "Physics", 5, 8));
        items.add(new ClubEvent("Robotics Meeting", "Lab A", 2, 2));

        //Print all items (polymorphism in action)
        System.out.println("=== All Plan Items ===");
        for (PlanItem item : items) {
            System.out.println(item.getDetails());
        }

        //Mark one as completed
        items.get(0).markCompleted();

        System.out.println("\n=== After Completing First Item ===");
        for (PlanItem item : items) {
            System.out.println(item.getDetails());
        }

        //Simple summary
        int totalRemainingHours = 0;
        PlanItem mostUrgent = null;

        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalRemainingHours += item.getEstimatedHours();

                if (mostUrgent == null ||
                        item.calculateUrgency() > mostUrgent.calculateUrgency()) {
                    mostUrgent = item;
                }
            }
        }

        System.out.println("\n=== Summary ===");
        System.out.println("Total Remaining Hours: " + totalRemainingHours);
        if (mostUrgent != null) {
            System.out.println("Most Urgent Item: " + mostUrgent.getDetails());
        }
    }
}