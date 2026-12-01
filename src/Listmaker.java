import java.util.ArrayList;
import java.util.Scanner;

public class Listmaker {

    private static final Scanner in = new Scanner(System.in);
    private static final ArrayList<String> list = new ArrayList<>();

    public static void main(String[] args) {

        boolean done = false;
        String choice;

        do {
            displayList();
            displayMenu();

            choice = SafeInput.getRegExString(in,
                    "Enter your menu choice",
                    "[AaDdIiPpQq]").toUpperCase();

            switch (choice) {
                case "A":
                    addItem();
                    break;

                case "D":
                    deleteItem();
                    break;

                case "I":
                    insertItem();
                    break;

                case "P":
                    printList();
                    break;

                case "Q":
                    done = quitProgram();
                    break;
            }

        } while (!done);

        System.out.println("Thank you for using Listmaker!");
    }

    // Displays the available menu options
    private static void displayMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("A - Add an item");
        System.out.println("D - Delete an item");
        System.out.println("I - Insert an item");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit");
    }

    // Displays the current list with item numbers
    private static void displayList() {
        System.out.println("\n===== CURRENT LIST =====");

        if (list.isEmpty()) {
            System.out.println("The list is empty.");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }

    // Adds an item to the end of the list
    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in,
                "Enter the item to add");

        list.add(item);

        System.out.println("Item added successfully.");
    }

    // Deletes an item from the specified position
    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("The list is empty. Nothing to delete.");
            return;
        }

        displayList();

        int position = SafeInput.getRangedInt(in,
                "Enter the item number to delete",
                1, list.size());

        String removedItem = list.remove(position - 1);

        System.out.println("Deleted: " + removedItem);
    }

    // Inserts an item at the specified position
    private static void insertItem() {
        displayList();

        int position = SafeInput.getRangedInt(in,
                "Enter the position to insert the item",
                1, list.size() + 1);

        String item = SafeInput.getNonZeroLenString(in,
                "Enter the item to insert");

        list.add(position - 1, item);

        System.out.println("Item inserted successfully.");
    }

    // Prints the current list
    private static void printList() {
        displayList();
    }

    // Confirms whether the user wants to quit
    private static boolean quitProgram() {
        return SafeInput.getYNConfirm(in,
                "Are you sure you want to quit?");
    }
}
