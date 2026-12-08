// Let user select an emoji or mood to a date. 
// Saves the emoji to the date. 

import java.util.Scanner;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap; 



public class emoji {
    private Map<Integer, String> emojis = new LinkedHashMap<>();
    private HashMap<LocalDate, String> savedEmojis = new HashMap<>();


    public emoji() {
    // Activity Emojis
    emojis.put(1, new String(Character.toChars(0x1F4DA))); // ??
    emojis.put(2, new String(Character.toChars(0x26BD)));  // ?
    emojis.put(3, new String(Character.toChars(0x1F389))); // ??
    emojis.put(4, new String(Character.toChars(0x1F3AE))); // ??
    emojis.put(5, new String(Character.toChars(0x1F373))); // ??
    emojis.put(6, new String(Character.toChars(0x1F3A8))); // ??
    emojis.put(7, new String(Character.toChars(0x1F6D2))); // ??
    emojis.put(8, new String(Character.toChars(0x1F4AA))); // ??
    emojis.put(9, new String(Character.toChars(0x1F483))); // ??
    emojis.put(10, new String(Character.toChars(0x1F4BB)));// ??

    // Face Emojis
    emojis.put(11, new String(Character.toChars(0x1F911))); // ??
    emojis.put(12, new String(Character.toChars(0x1F62D))); // ??
    emojis.put(13, new String(Character.toChars(0x1F913))); // ??
    emojis.put(14, new String(Character.toChars(0x1F923))); // ??
    emojis.put(15, new String(Character.toChars(0x1F60D))); // ??
    emojis.put(16, new String(Character.toChars(0x1F600))); // ??
    emojis.put(17, new String(Character.toChars(0x1F63C))); // ??
    emojis.put(18, new String(Character.toChars(0x1F973))); // ??
    emojis.put(19, new String(Character.toChars(0x1F631))); // ??
    emojis.put(20, new String(Character.toChars(0x1F621))); // ??
    
    // Extra emojis
    emojis.put(21, new String(Character.toChars(0x2757))); // ?
    emojis.put(22, new String(Character.toChars(0x2705))); // ?
    emojis.put(23, new String(Character.toChars(0x267F))); // ?
    emojis.put(24, new String(Character.toChars(0x1F30D))); // ??
    emojis.put(25, new String(Character.toChars(0x1F3B6))); // ??

}


    // Loop for showing emojis to choose from ---------------------------------------------
    public void showEmojis() {
        System.out.println("\n--- Pick an Emoji ---");
        for (Map.Entry<Integer, String> entry : emojis.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue());
        }
        
        System.out.println("0. No emoji");
    }


    // User input for picking an emoji
    public String pickEmoji(Scanner scanner) {
        showEmojis();

        while (true) {
            System.out.print("Choose an emoji number: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice == 0) {
                    return "";
                }
                if (emojis.containsKey(choice)) {
                    return emojis.get(choice);
                }
            } catch (NumberFormatException e) {
                // Not a valid whole number
            }

            System.out.println("Invalid selection. Pick a number from the list or 0.");
        }
    }

        
    public void saveEmoji(LocalDate date, String selectedEmoji) {
        if (selectedEmoji == null || selectedEmoji.isEmpty()) {
            savedEmojis.remove(date);
        } else {
            savedEmojis.put(date, selectedEmoji);
        }
    }

    public String getEmoji(LocalDate date) {
        return savedEmojis.get(date);
    }
}



/*
Can you please include 
------------------------------------------------------------------
private HashMap<LocalDate, String> savedEmojis = new HashMap<>();

public void saveEmoji(LocalDate date, String selectedEmoji) {

    if (selectedEmoji == null || selectedEmoji.isEmpty()) {
        savedEmojis.remove(date);
    } else {
        savedEmojis.put(date, selectedEmoji);
    }
}

public String getEmoji(LocalDate date) {
    return savedEmojis.get(date);
} 
------------------------------------------------------------------
you might have to import the following: 

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap; 

this is what helps connect emoji.java to calendar.java so that the emoji can be saved to a date. 
*/