// When you compile and run the program, use these commands in the terminal: 
// --------------------------------------------------------------------------
// Windows: 
// javac -encoding UTF-8 *.java - to compile
// chcp 65001 - allows emojis (You might not need this)
// java main - runs main
// --------------------------------------------------------------------------
// Mac:
// javac -encoding UTF-8 *.java - to compile
// java main - runs main
// --------------------------------------------------------------------------

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        activityManager manager = new activityManager();
        emoji emojiManager = new emoji();
        calendar cal = new calendar(manager, emojiManager);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            // Displays the menu for student life app
            while (running) {
                System.out.println("\n_________ Student Life ________");
                System.out.println("1. Display Calendar");
                System.out.println("2. Previous Month");
                System.out.println("3. Next Month");
                System.out.println("4. Select a Date & Manage Day");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine().trim();

                switch (choice) {
                    // Displays the calendar for current month
                    case "1" -> cal.displayCalendar();
                    // Displays the previous month from current month
                    case "2" -> {
                        cal.previousMonth();
                        cal.displayCalendar();
                    }
                    // Displays the next month from current month
                    case "3" -> {
                        cal.nextMonth();
                        cal.displayCalendar();
                    }
                    // Allows user to select the day of current month
                    case "4" -> {
                        cal.displayCalendar();
                        LocalDate selectedDate = cal.selectDate(scanner);
                        manageSelectedDate(scanner, selectedDate, manager, emojiManager);
                    }
                    // Exits program
                    case "0" -> {
                        running = false;
                        System.out.println("Exiting program...");
                    }
                    // Output for any invalid options
                    default -> System.out.println("Invalid option. Please try again.");
                }
            }
        }
    }

    private static void manageSelectedDate(Scanner scanner, LocalDate selectedDate, activityManager manager, emoji emojiManager) {

        boolean managingDay = true;

        while (managingDay) {
            String currentEmoji = emojiManager.getEmoji(selectedDate);
            System.out.println("\n--- Managing " + selectedDate
                    + (currentEmoji != null && !currentEmoji.isEmpty() ? " " + currentEmoji : "")
                    + " ---");
            manager.displayActivities(selectedDate.atStartOfDay());


            // 2ND MENU, outputs for managing the day for the month
            System.out.println("\n1. Set / Change Emoji for this date");
            System.out.println("2. Add Activity");
            System.out.println("3. Edit Activity");
            System.out.println("4. Delete Activity");
            System.out.println("0. Back to Calendar Menu");
            System.out.print("Choose an option: ");

            String action = scanner.nextLine().trim();
            // Cases for 2nd menu: Setting the emoji for date, entering description, 
            switch (action) {
                // Setting the emoji for selected date
                case "1" -> {
                    String chosenEmoji = emojiManager.pickEmoji(scanner);
                    emojiManager.saveEmoji(selectedDate, chosenEmoji);
                    System.out.println("Emoji updated for " + selectedDate + "!");
                } 
                // Allows user to enter activity for selected date
                case "2" -> {
                    LocalTime time = activityManager.readTime(scanner);
                    if (time == null) {
                        break;
                    }
                    System.out.print("Enter the activity: ");
                    String description = scanner.nextLine().trim();
                    if (description.isEmpty()) {
                        System.out.println("Activity description cannot be empty.");
                    } else {
                        manager.addActivity(selectedDate.atTime(time), description);
                        System.out.println("Activity added successfully!");
                    }
                }
                // Output if there are no activities to be EDITED
                case "3" -> {
                    if (!manager.hasActivities(selectedDate)) {
                        System.out.println("No activities to edit on " + selectedDate + ".");
                        break;
                    }
                    System.out.print("Enter the activity number to edit: ");
                    Integer index = activityManager.readIndex(scanner);
                    if (index == null) {
                        break;
                    }
                    LocalTime newTime = activityManager.readTime(scanner);
                    if (newTime == null) {
                        break;
                    }
                    System.out.print("Enter the new activity description: ");
                    String newDescription = scanner.nextLine().trim();
                    if (newDescription.isEmpty()) {
                        System.out.println("Activity description cannot be empty.");
                    } else {
                        manager.editActivity(selectedDate.atStartOfDay(), index, newTime, newDescription);
                    }
                }
                // Output for if there are no activities to be DELETED
                case "4" -> {
                    if (!manager.hasActivities(selectedDate)) {
                        System.out.println("No activities to delete on " + selectedDate + ".");
                        break;
                    }
                    System.out.print("Enter the activity number to delete: ");
                    Integer index = activityManager.readIndex(scanner);
                    if (index == null) {
                        break;
                    }
                    manager.deleteActivity(selectedDate.atStartOfDay(), index);
                }

                case "0" -> managingDay = false;

                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }
}