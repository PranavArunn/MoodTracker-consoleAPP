import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;


public class MoodTracker {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        ArrayList<Mood> moods = new ArrayList<>();

        while (true) {
            System.out.println("Press 'a' to add mood\n" +
                    "'d' to delete mood(s)\n" +
                    "'e' to edit mood\n" +
                    "'s' to search for moods\n" +
                    "'M' to get all moods\n" +
                    "'w' to write the moods to a file\n" +
                    "Type 'Exit' to exit");



            String menuOption = sc.nextLine();
            switch (menuOption) {
                case "a":
                    System.out.println("Enter the mood name");
                    String moodname = sc.nextLine();
                    System.out.println("Are you tracking the mood for a current day? y/n");
                    String isForCurrentDate = sc.nextLine();
                    Mood moodToadd = null;
                    if(isForCurrentDate.equalsIgnoreCase("n")){
                        try {
                            System.out.println("Input the date in MM/dd/yyyy format:");
                            String moodDateStr = sc.nextLine();
                            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                            LocalDate moodDate = LocalDate.parse(moodDateStr, dateFormatter);
                            System.out.println("Input the time in HH:mm:ss format:");
                            String moodTimeStr = sc.nextLine();
                            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                            LocalTime moodTime = LocalTime.parse(moodTimeStr, timeFormatter);
                            System.out.println("Add notes about this mood");
                            String moodNotes = sc.nextLine();
                            if (moodNotes.strip().equalsIgnoreCase("")) {
                                moodToadd = new Mood(moodname, moodDate, moodTime);
                            } else {
                                moodToadd = new Mood(moodname, moodDate, moodTime, moodNotes);
                            }
                        }catch(DateTimeParseException e){
                            System.out.println("Incorrect date or time format" + e.getMessage());
                            continue;
                        }

                    }
                    else{
                        System.out.println("Add notes about this mood");
                        String moodNotes = sc.nextLine();
                        if(moodNotes.strip().equalsIgnoreCase("")) {
                            moodToadd = new Mood(moodname);
                        } else {
                            moodToadd = new Mood(moodname, moodNotes);
                        }
                    }

                    try{
                        boolean isValid = isMoodValid(moodToadd, moods);
                        if(isValid){
                            moods.add(moodToadd);
                            System.out.println("The mood has been added to the tracker");
                            continue;
                        }
                    } catch(InvalidMoodException e){
                        System.out.println("The mood is not valid" + e.getMessage());
                    }

                    continue;
                case "d":
                    System.out.println("Enter '1' to delete all moods by date\n"+
                            "Enter '2' to delete a specific mood");
                    String deleteVariant = sc.nextLine();
                    if(deleteVariant.equals("1")) {
                        try {
                            System.out.println("Input the date in MM/dd/yyyy format:");
                            String moodDateStr = sc.nextLine();
                            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                            LocalDate moodDate = LocalDate.parse(moodDateStr, dateFormatter);
                            boolean areMoodsDeleted = deleteMoods(moodDate, moods);
                            if (areMoodsDeleted) {
                                System.out.println("The moods have been deleted");
                            } else {
                                System.out.println("No matching moods found");
                            }
                        } catch (DateTimeParseException dfe) {
                            System.out.println("Incorrect format of date. Cannot delete mood.");
                            continue;
                        }
                    }
                    else if(deleteVariant.equals("2")){
                        try{
                            System.out.println("Enter the mood name");
                            moodname = sc.nextLine();
                            System.out.println("Input the date in MM/dd/yyyy format:");
                            String moodDateStr = sc.nextLine();
                            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                            LocalDate moodDate = LocalDate.parse(moodDateStr, dateFormatter);
                            System.out.println("Input the time in HH:mm:ss format:");
                            String moodTimeStr = sc.nextLine();
                            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                            LocalTime moodTime = LocalTime.parse(moodTimeStr, timeFormatter);
                            Mood delMood = new Mood(moodname, moodDate, moodTime);
                            boolean isMoodDeleted = deleteMood(delMood, moods);

                            if(isMoodDeleted) {
                                System.out.println("The mood has been deleted");
                            } else {
                                System.out.println("No matching mood found");
                            }
                        }
                        catch (DateTimeParseException e){
                            System.out.println("Incorrect date and time format" + e.getMessage());
                            continue;
                        }
                    }
                    continue;
                case "e":

                    Mood moodToEdit = null;
                    try {
                        System.out.println("Enter the mood name");
                        moodname = sc.nextLine();
                        System.out.println("Input the date in MM/dd/yyyy format:");
                        String moodDateStr = sc.nextLine();
                        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                        LocalDate moodDate = LocalDate.parse(moodDateStr, dateFormatter);
                        System.out.println("Input the time in HH:mm:ss format:");
                        String moodTimeStr = sc.nextLine();
                        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                        LocalTime moodTime = LocalTime.parse(moodTimeStr, timeFormatter);
                        System.out.println("Add new notes about this mood");
                        String moodNotes = sc.nextLine();
                        if(moodNotes.strip().equalsIgnoreCase("")) {
                            System.out.println("No notes entered");
                            continue;
                        } else {
                            moodToEdit = new Mood(moodname, moodDate, moodTime, moodNotes);
                            boolean isMoodEdited = editMood(moodToEdit, moods);
                            if(isMoodEdited) {
                                System.out.println("The mood has been successfully edited");
                            } else {
                                System.out.println("No matching mood could be found");
                            }
                        }
                    } catch (DateTimeParseException dfe) {
                        System.out.println("Incorrect format of date or time. Cannot create mood.");
                        continue;
                    }

                    continue;
                case "s":
                    System.out.println("Enter '1' to search for all moods by date\n"+
                            "Enter '2' to search for a specific mood");
                    String searchVariant = sc.nextLine();
                    if(searchVariant.equals("1")) {
                        try {
                            System.out.println("Input the date in MM/dd/yyyy format:");
                            String moodDateStr = sc.nextLine();
                            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                            LocalDate moodDate = LocalDate.parse(moodDateStr, dateFormatter);
                            searchMoods(moodDate, moods);
                        } catch (DateTimeParseException dfe) {
                            System.out.println("Incorrect format of date. Cannot search mood.");
                            continue;
                        }
                    } else if (searchVariant.equals("2")) {
                        try {
                            System.out.println("Enter the mood name");
                            moodname = sc.nextLine();
                            System.out.println("Input the date in MM/dd/yyyy format:");
                            String moodDateStr = sc.nextLine();
                            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                            LocalDate moodDate = LocalDate.parse(moodDateStr, dateFormatter);
                            System.out.println("Input the time in HH:mm:ss format:");
                            String moodTimeStr = sc.nextLine();
                            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                            LocalTime moodTime = LocalTime.parse(moodTimeStr, timeFormatter);
                            Mood delMood = new Mood(moodname, moodDate, moodTime);
                            searchMood(delMood, moods);
                        } catch (DateTimeParseException dfe) {
                            System.out.println("Incorrect format of date or time. Cannot search mood.");
                            continue;
                        }
                    }


                    continue;
                case "M":
                    for(Mood moodObj: moods) {
                        System.out.println(moodObj);
                    }

                    continue;
                case "w":

                   try(PrintWriter writer = new PrintWriter(new FileWriter("Moods.txt"))){
                       for(Mood mood: moods){
                           writer.println(mood+ "\n\n");

                       }
                   }catch (IOException e){
                       System.out.println("Error in file writing" + e.getMessage());
                   }


                    continue;
                case "Exit":
                    System.out.println("Thank you for using the MoodTracker. Goodbye!");
                    break;
                default:
                    System.out.println("Not a valid input!");
                    continue;
            }


        }
    }

    public static boolean isMoodValid(Mood mood, ArrayList<Mood> moodslist) throws InvalidMoodException {
        for(Mood tempmood: moodslist){
            if(tempmood.equals(mood)){
                throw new InvalidMoodException();
            }
        }

        return true;
    }

    public static boolean deleteMoods(LocalDate moodDate, ArrayList<Mood> moodsList) {
        boolean removed = false;
        for(Mood tempMood: moodsList) {
            if (tempMood.getDate().equals(moodDate)) {
                moodsList.remove(tempMood);
                removed = true;
            }
        }
        return removed;
    }

    public static boolean deleteMood(Mood mood, ArrayList<Mood> moodsList) {
        for(Mood tempMood: moodsList) {
            if (tempMood.equals(mood)) {
                moodsList.remove(tempMood);
                return true;
            }
        }
        return false;
    }

    public static boolean editMood(Mood moodToEdit, ArrayList<Mood> moodsList) {
        for(Mood tempMood: moodsList) {
            if (tempMood.equals(moodToEdit)) {
                tempMood.setNotes(moodToEdit.getNotes());
                return true;
            }
        }
        return false;
    }

    public static void searchMoods(LocalDate moodDate, ArrayList<Mood> moodsList) {
        boolean found = false;
        for(Mood tempMood: moodsList) {
            if (tempMood.getDate().equals(moodDate)) {
                found = true;
                System.out.println(tempMood);
            }
        }
        if(!found) {
            System.out.println("No matching records could be found!");
        }
    }

    public static void searchMood(Mood mood, ArrayList<Mood> moodsList) {
        boolean found = false;

        for(Mood tempMood: moodsList) {
            if (tempMood.equals(mood)) {
                found = true;
                System.out.println(tempMood);
            }
        }
        if(!found) {
            System.out.println("No matching records could be found!");
        }
    }




}
