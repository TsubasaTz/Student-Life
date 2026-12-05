// Adds the activity to the selected date. 
// Displays the saved activities.
// Edits and deletes activities. 
// Use Hashmaps and Arraylists to store activities. 
// Use Insertion Sort to sort activtieis by time (earliest to latest)

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class activityManager {

    // Stores all the activities saved from the student, based on date.
    private HashMap<LocalDate, ArrayList<ScheduledActivity>> activities;

    // Formatting the time in 24 hour clock. 
    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm");

    // One schedule activity with time and description and date.
    private static class ScheduledActivity {

        private LocalDateTime dateTime;
        private String description;

        public ScheduledActivity(LocalDateTime dateTime, String description) {
            this.dateTime = dateTime;
            this.description = description;
        }
    }

    // Constructor for the Hasmap to store the activities. 
    public activityManager() {
        activities = new HashMap<>();
    }

    // Adds an activity to the date selected by the user with a description. 
    public void addActivity(LocalDateTime date, String description) {

        if (date == null || description == null || description.trim().isEmpty()) {
            return;
        }

        LocalDate key = date.toLocalDate();

        if (!activities.containsKey(key)) {
            activities.put(key, new ArrayList<ScheduledActivity>());
        }

        ScheduledActivity activity = new ScheduledActivity(date, description.trim());

        activities.get(key).add(activity);

        insertionSort(key);
    }

    // Show all the activities on the date selected by the user. 
    public void displayActivities(LocalDateTime date) {

        if (date == null) {
            System.out.println("Invalid date.");
            return;
        }

        LocalDate key = date.toLocalDate();

        if (!activities.containsKey(key) || activities.get(key).isEmpty()) {
            System.out.println("No activities found for " + key);
            return;
        }

        ArrayList<ScheduledActivity> activityList = activities.get(key);

        insertionSort(key);

        System.out.println("Activities for " + key + ":");

        for (int i = 0; i < activityList.size(); i++) {

            ScheduledActivity activity = activityList.get(i);

            System.out.println((i + 1) + ". "
                    + activity.dateTime.format(TIME_FORMAT)
                    + " - " + activity.description);
        }
    }

    public boolean hasActivities(LocalDate date) {
        return date != null && activities.containsKey(date)
                && !activities.get(date).isEmpty();
    }

    // Edit an existing activity description.
    public void editActivity(LocalDateTime date, int index, String newDescription) {

        if (date == null || newDescription == null || newDescription.trim().isEmpty()) {
            System.out.println("Invalid activity or description.");
            return;
        }

        LocalDate key = date.toLocalDate();

        if (!activities.containsKey(key)) {
            System.out.println("No activities found for the given date.");
            return;
        }

        ArrayList<ScheduledActivity> activityList = activities.get(key);

        if (index < 0 || index >= activityList.size()) {
            System.out.println("Invalid activity number.");
            return;
        }

        activityList.get(index).description = newDescription.trim();

        System.out.println("Activity updated successfully!");
    }

    public void editActivity(LocalDateTime date, int index,
                             LocalTime newTime, String newDescription) {

        if (date == null || newTime == null
                || newDescription == null || newDescription.trim().isEmpty()) {
            System.out.println("Invalid activity or description.");
            return;
        }

        LocalDate key = date.toLocalDate();

        if (!activities.containsKey(key)) {
            System.out.println("No activities found for the given date.");
            return;
        }

        ArrayList<ScheduledActivity> activityList = activities.get(key);

        if (index < 0 || index >= activityList.size()) {
            System.out.println("Invalid activity number.");
            return;
        }

        ScheduledActivity activity = activityList.get(index);

        activity.dateTime = key.atTime(newTime);
        activity.description = newDescription.trim();

        insertionSort(key);

        System.out.println("Activity updated successfully!");
    }

    // Deletes an activity. 
    public void deleteActivity(LocalDateTime date, int index) {

        if (date == null) {
            System.out.println("Invalid date.");
            return;
        }

        LocalDate key = date.toLocalDate();

        if (!activities.containsKey(key)) {
            System.out.println("No activities found for the given date.");
            return;
        }

        ArrayList<ScheduledActivity> activityList = activities.get(key);

        if (index < 0 || index >= activityList.size()) {
            System.out.println("Invalid activity number.");
            return;
        }

        activityList.remove(index);

        if (activityList.isEmpty()) {
            activities.remove(key);
        }

        System.out.println("Activity deleted successfully!");
    }

    // Sorts activity from earliest to latest with insertion sort.
    public void insertionSort(LocalDate date) {

        if (!activities.containsKey(date)) {
            return;
        }

        ArrayList<ScheduledActivity> activityList = activities.get(date);

        for (int i = 1; i < activityList.size(); i++) {

            ScheduledActivity current = activityList.get(i);

            int j = i - 1;

            while (j >= 0 &&
                    activityList.get(j).dateTime.isAfter(current.dateTime)) {

                activityList.set(j + 1, activityList.get(j));

                j--;
            }

            activityList.set(j + 1, current);
        }
    }

    // Validates the date input from the student. 
    private static LocalDateTime readDate(Scanner scanner) {

        System.out.print("Enter the date (yyyy-MM-dd): ");

        String dateInput = scanner.nextLine().trim();

        try {
            return LocalDate.parse(dateInput).atStartOfDay();

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use yyyy-MM-dd.");
            return null;
        }
    }

    // Validates the time input from the student.
    private static LocalTime readTime(Scanner scanner) {

        System.out.print("Enter the time (HH:mm): ");

        String timeInput = scanner.nextLine().trim();

        try {
            return LocalTime.parse(timeInput, TIME_FORMAT);

        } catch (DateTimeParseException e) {
            System.out.println("Invalid time. Use HH:mm.");
            return null;
        }
    }

    // Take an activity number and converts it into an ArrayList index.
    private static Integer readIndex(Scanner scanner) {

        try {
            return Integer.parseInt(scanner.nextLine().trim()) - 1;

        } catch (NumberFormatException e) {
            System.out.println("Invalid activity number.");
            return null;
        }
    }

    // Main method for the activity manager to show in the terminal.
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        activityManager manager = new activityManager();

        System.out.println("This is the activity manager. Use this class to manage your activities.");

        while (true) {

            System.out.println("\n1. Add activity");
            System.out.println("2. Display activities");
            System.out.println("3. Edit activity");
            System.out.println("4. Delete activity");
            System.out.println("5. Exit");

            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("5")) {
                break;
            }

            if (!choice.equals("1") && !choice.equals("2")
                    && !choice.equals("3") && !choice.equals("4")) {

                System.out.println("Invalid option.");
                continue;
            }

            LocalDateTime date = readDate(scanner);

            if (date == null) {
                continue;
            }

            if (choice.equals("1")) {

                LocalTime time = readTime(scanner);

                if (time == null) {
                    continue;
                }

                System.out.print("Enter the activity: ");

                String description = scanner.nextLine().trim();

                if (description.isEmpty()) {
                    System.out.println("Activity description cannot be empty.");
                } else {
                    manager.addActivity(date.toLocalDate().atTime(time), description);
                    System.out.println("Activity added successfully!");
                }

            } else if (choice.equals("2")) {

                manager.displayActivities(date);

            } else {

                manager.displayActivities(date);

                System.out.print("Enter the activity number: ");

                Integer index = readIndex(scanner);

                if (index == null) {
                    continue;
                }

                if (choice.equals("3")) {

                    LocalTime newTime = readTime(scanner);

                    if (newTime == null) {
                        continue;
                    }

                    System.out.print("Enter the new description: ");

                    String newDescription = scanner.nextLine().trim();

                    if (newDescription.isEmpty()) {
                        System.out.println("Activity description cannot be empty.");
                    } else {
                        manager.editActivity(date, index, newTime, newDescription);
                    }

                } else {

                    manager.deleteActivity(date, index);
                }
            }
        }

        scanner.close();
    }
}