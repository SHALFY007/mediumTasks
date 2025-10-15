import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Project1 {
    public static void main(String[] args) {
        Map<String, LibraryItem> library = new HashMap<>();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean isRunning = true;

            while (isRunning) {
                System.out.println("\nChoose action:\n1. Add item\n2. Find item\n3. Show all items\n4. Exit");
                String action = scanner.nextLine();

                switch (action) {
                    case "1":
                        addItem(scanner, library);
                        break;
                    case "2":
                        findItem(scanner, library);
                        break;
                    case "3":
                        showAllItems(library);
                        break;
                    case "4":
                        isRunning = false;
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Undefined command. Please try again.");
                        break;
                }
            }
        }
    }

    private static void addItem(Scanner scanner, Map<String, LibraryItem> library) {
        System.out.println("Enter item type (1 - Book, 2 - Magazine):");
        String type = scanner.nextLine();

        if (!type.equals("1") && !type.equals("2")) {
            System.out.println("Invalid type.");
            return;
        }

        System.out.println("Enter unique number (ISBN/article):");
        String number = scanner.nextLine();
        System.out.println("Enter title:");
        String title = scanner.nextLine();
        System.out.println("Enter author:");
        String author = scanner.nextLine();

        LibraryItem newItem;
        if (type.equals("1")) {
            newItem = new Book(title, author);
        } else {
            newItem = new Magazine(title, author);
        }
        library.put(number, newItem);
        System.out.println("Item added successfully!");
    }

    private static void findItem(Scanner scanner, Map<String, LibraryItem> library) {
        System.out.println("Enter number of item to find:");
        String number = scanner.nextLine();
        LibraryItem item = library.get(number);

        if (item != null) {
            System.out.println("Found item: " + item);
        } else {
            System.out.println("Item with number '" + number + "' not found.");
        }
    }

    private static void showAllItems(Map<String, LibraryItem> library) {
        if (library.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }
        System.out.println("--- Library Catalog ---");
        for (Map.Entry<String, LibraryItem> entry : library.entrySet()) {
            System.out.println("Article: " + entry.getKey() + " | Item: " + entry.getValue());
        }
        System.out.println("---------------------");
    }
}

interface LibraryItem {
    String getTitle();
    String getAuthor();
}

abstract class AbstractLibraryItem implements LibraryItem {
    private String title;
    private String author;

    public AbstractLibraryItem(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public String getAuthor() {
        return this.author;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [Title: '" + title + "', Author: '" + author + "']";
    }
}

class Book extends AbstractLibraryItem {
    public Book(String title, String author) {
        super(title, author);
    }
}

class Magazine extends AbstractLibraryItem {
    public Magazine(String title, String author) {
        super(title, author);
    }
}