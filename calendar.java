
 // Displays the calendar in the console.
 // Shows the dates and their saved emojis.
 // Lets the user select a date from the calendar.

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Scanner;

public class calendar {

    // Current month being displayed.
    private YearMonth currentMonth;

    // Connects the calendar to activityManager.
    private activityManager activityManager;

    // Connects the calendar to emoji.java.
    private emoji emojiManager;

    // Constructor.
    public calendar(activityManager manager, emoji emojiManager) {

        // Display the current month.
        currentMonth = YearMonth.now();

        // Connect this calendar to activityManager.
        this.activityManager = manager;

        // Connect this calendar to emoji.java.
        this.emojiManager = emojiManager;
    }

    // Displays the calendar for the current month.
    public void displayCalendar() {

        // Print the current month and year.
        System.out.println("\n       "
                + currentMonth.getMonth().getDisplayName(
                        TextStyle.FULL, Locale.ENGLISH)
                + " " + currentMonth.getYear());

        // Print the days of the week.
        System.out.println("Sun  Mon  Tue  Wed  Thu  Fri  Sat");

        // Find the first day of the month.
        LocalDate firstDay = currentMonth.atDay(1);

        // Find which day the month starts on.
        int startDay = firstDay.getDayOfWeek().getValue() % 7;

        // Print spaces before the first date.
        for (int i = 0; i < startDay; i++) {
            System.out.print("     ");
        }

        // Get the number of days in the month.
        int daysInMonth = currentMonth.lengthOfMonth();

        // Display each date in the month.
        for (int day = 1; day <= daysInMonth; day++) {

            // Create a LocalDate for the current day.
            LocalDate date = currentMonth.atDay(day);

            // Check whether activities are saved for this date.
            boolean hasActivity = activityManager.hasActivities(date);

            // Get the emoji saved for this date from emoji.java.
            String selectedEmoji = emojiManager.getEmoji(date);

            // Display the date with its activity indicator or emoji.
            if (hasActivity && selectedEmoji != null
                    && !selectedEmoji.isEmpty()) {

                System.out.printf("%2d%s* ", day, selectedEmoji);

            } else if (hasActivity) {

                System.out.printf("%2d *  ", day);

            } else if (selectedEmoji != null && !selectedEmoji.isEmpty()) {

                System.out.printf("%2d%s  ", day, selectedEmoji);

            } else {

                System.out.printf("%2d   ", day);
            }

            // Move to a new line after Saturday.
            if ((startDay + day) % 7 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }

    // Lets the user select a date from the calendar.
    public LocalDate selectDate(Scanner scanner) {

        int day;

        while (true) {

            System.out.print("\nEnter a day to select (1-"
                    + currentMonth.lengthOfMonth() + "): ");

            try {

                // Read the user's selected day.
                day = Integer.parseInt(scanner.nextLine().trim());

                // Check whether the selected day is valid.
                if (day >= 1 && day <= currentMonth.lengthOfMonth()) {
                    return currentMonth.atDay(day);
                }

            } catch (NumberFormatException e) {
                // Handle invalid input.
            }

            System.out.println("Invalid date. Please try again.");
        }
    }

    // Moves to the previous month.
    public void previousMonth() {
        currentMonth = currentMonth.minusMonths(1);
    }

    // Moves to the next month.
    public void nextMonth() {
        currentMonth = currentMonth.plusMonths(1);
    }

    // Main method for testing the calendar in the terminal.
    public static void main(String[] args) {

        // Create an activity manager.
        activityManager manager = new activityManager();

        // Create an emoji manager.
        emoji emojiManager = new emoji();

        // Create a calendar and connect both classes.
        calendar cal = new calendar(manager, emojiManager);

        // Create a Scanner for user input.
        Scanner scanner = new Scanner(System.in);

        int choice;

        // Keep displaying the menu until the user exits.
        do {

            System.out.println("\n---- Student Life Calendar ----");
            System.out.println("1. Display Calendar");
            System.out.println("2. Select a Date");
            System.out.println("3. Previous Month");
            System.out.println("4. Next Month");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            try {

                choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {

                    case 1:
                        // Display the calendar.
                        cal.displayCalendar();
                        break;

                    case 2:
                        // Let the student pick a date.
                        LocalDate selectedDate = cal.selectDate(scanner);

                        System.out.println("You selected: " + selectedDate);

                        // Display activities saved on the selected date.
                        manager.displayActivities(selectedDate.atStartOfDay());

                        // Let the student pick an emoji for that date.
                        String selectedEmoji = emojiManager.pickEmoji(scanner);

                        // Save the selected emoji to the chosen date.
                        emojiManager.saveEmoji(selectedDate, selectedEmoji);

                        System.out.println("Emoji saved!");

                        break;

                    case 3:
                        // Display the previous month.
                        cal.previousMonth();
                        cal.displayCalendar();
                        break;

                    case 4:
                        // Display the next month.
                        cal.nextMonth();
                        cal.displayCalendar();
                        break;

                    case 0:
                        // Exit the calendar.
                        System.out.println("Exiting calendar...");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } catch (NumberFormatException e) {

                // Handle invalid inputs.
                choice = -1;
                System.out.println("Please enter a valid number.");
            }

        } while (choice != 0);

        // Close Scanner.
        scanner.close();
    }
}
