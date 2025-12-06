
---

## 💻 Full Java Source Code – `CityLibraryApp.java`

Single file with **Book**, **Member**, **LibraryManager**, and **main**.

```java
/*
 * Java Programming – Assignment 04
 * Project Title: City Library Digital Management System
 *
 * Student Name  : Sabir
 * Roll No       : 2501011308
 * Programme     : B.Tech CS (Core)
 * Section       : D
 * University    : K.R. Mangalam University
 * Faculty       : Mr. Suman K D
 */

import java.io.*;
import java.util.*;

// ======================= Book Class ===========================
class Book implements Comparable<Book> {
    private int bookId;
    private String title;
    private String author;
    private String category;
    private boolean isIssued;

    public Book(int bookId, String title, String author, String category, boolean isIssued) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isIssued = isIssued;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public boolean isIssued() { return isIssued; }

    public void markAsIssued() {
        isIssued = true;
    }

    public void markAsReturned() {
        isIssued = false;
    }

    public void displayBookDetails() {
        System.out.println("Book ID   : " + bookId);
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        System.out.println("Category  : " + category);
        System.out.println("Issued    : " + (isIssued ? "Yes" : "No"));
        System.out.println("---------------------------------");
    }

    // Format for file storage
    public String toFileString() {
        return bookId + "|" + title + "|" + author + "|" + category + "|" + isIssued;
    }

    public static Book fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 5) return null;
        try {
            int id = Integer.parseInt(parts[0]);
            String t = parts[1];
            String a = parts[2];
            String c = parts[3];
            boolean issued = Boolean.parseBoolean(parts[4]);
            return new Book(id, t, a, c, issued);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // Comparable: sort by title (natural order)
    @Override
    public int compareTo(Book other) {
        return this.title.compareToIgnoreCase(other.title);
    }
}

// ======================= Member Class =========================
class Member {
    private int memberId;
    private String name;
    private String email;
    private List<Integer> issuedBooks;

    public Member(int memberId, String name, String email, List<Integer> issuedBooks) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.issuedBooks = issuedBooks != null ? issuedBooks : new ArrayList<>();
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<Integer> getIssuedBooks() { return issuedBooks; }

    public void addIssuedBook(int bookId) {
        if (!issuedBooks.contains(bookId)) {
            issuedBooks.add(bookId);
        }
    }

    public void returnIssuedBook(int bookId) {
        issuedBooks.remove(Integer.valueOf(bookId));
    }

    public void displayMemberDetails() {
        System.out.println("Member ID : " + memberId);
        System.out.println("Name      : " + name);
        System.out.println("Email     : " + email);
        System.out.print("Issued Books: ");
        if (issuedBooks.isEmpty()) {
            System.out.println("None");
        } else {
            for (Integer id : issuedBooks) {
                System.out.print(id + " ");
            }
            System.out.println();
        }
        System.out.println("---------------------------------");
    }

    // Format for file storage
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append(memberId).append("|")
          .append(name).append("|")
          .append(email).append("|");
        for (int i = 0; i < issuedBooks.size(); i++) {
            sb.append(issuedBooks.get(i));
            if (i < issuedBooks.size() - 1) sb.append(",");
        }
        return sb.toString();
    }

    public static Member fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 4) return null;
        try {
            int id = Integer.parseInt(parts[0]);
            String name = parts[1];
            String email = parts[2];
            List<Integer> issued = new ArrayList<>();
            if (!parts[3].isEmpty()) {
                String[] bookIds = parts[3].split(",");
                for (String b : bookIds) {
                    if (!b.trim().isEmpty()) {
                        issued.add(Integer.parseInt(b.trim()));
                    }
                }
            }
            return new Member(id, name, email, issued);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

// ======================= LibraryManager Class ==================
class LibraryManager {

    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, Member> members = new HashMap<>();
    private Set<String> categories = new HashSet<>();
    private Scanner sc = new Scanner(System.in);

    private static final String BOOK_FILE = "books.txt";
    private static final String MEMBER_FILE = "members.txt";

    private int nextBookId = 100;
    private int nextMemberId = 200;

    public LibraryManager() {
        loadFromFile();
    }

    // ------------ File Handling --------------

    public void loadFromFile() {
        // Load books
        File bookFile = new File(BOOK_FILE);
        if (bookFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(bookFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    Book b = Book.fromFileString(line);
                    if (b != null) {
                        books.put(b.getBookId(), b);
                        categories.add(b.getCategory());
                        nextBookId = Math.max(nextBookId, b.getBookId() + 1);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading books.txt: " + e.getMessage());
            }
        }

        // Load members
        File memberFile = new File(MEMBER_FILE);
        if (memberFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(memberFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    Member m = Member.fromFileString(line);
                    if (m != null) {
                        members.put(m.getMemberId(), m);
                        nextMemberId = Math.max(nextMemberId, m.getMemberId() + 1);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading members.txt: " + e.getMessage());
            }
        }
    }

    public void saveToFile() {
        // Save books
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOK_FILE))) {
            for (Book b : books.values()) {
                bw.write(b.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing books.txt: " + e.getMessage());
        }

        // Save members
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(MEMBER_FILE))) {
            for (Member m : members.values()) {
                bw.write(m.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing members.txt: " + e.getMessage());
        }
    }

    // ------------ Library Operations --------------

    public void addBook() {
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine().trim();

        System.out.print("Enter Author: ");
        String author = sc.nextLine().trim();

        System.out.print("Enter Category: ");
        String category = sc.nextLine().trim();

        int id = nextBookId++;
        Book b = new Book(id, title, author, category, false);
        books.put(id, b);
        categories.add(category);

        saveToFile();

        System.out.println("Book added successfully with ID: " + id);
    }

    public void addMember() {
        System.out.print("Enter Member Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        int id = nextMemberId++;
        Member m = new Member(id, name, email, new ArrayList<>());
        members.put(id, m);

        saveToFile();

        System.out.println("Member added successfully with ID: " + id);
    }

    public void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int bookId = readInt();

        Book b = books.get(bookId);
        if (b == null) {
            System.out.println("Book not found.");
            return;
        }
        if (b.isIssued()) {
            System.out.println("Book is already issued.");
            return;
        }

        System.out.print("Enter Member ID: ");
        int memberId = readInt();

        Member m = members.get(memberId);
        if (m == null) {
            System.out.println("Member not found.");
            return;
        }

        b.markAsIssued();
        m.addIssuedBook(bookId);
        saveToFile();

        System.out.println("Book " + bookId + " issued to member " + memberId + ".");
    }

    public void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int bookId = readInt();

        Book b = books.get(bookId);
        if (b == null) {
            System.out.println("Book not found.");
            return;
        }
        if (!b.isIssued()) {
            System.out.println("This book is not currently issued.");
            return;
        }

        System.out.print("Enter Member ID: ");
        int memberId = readInt();

        Member m = members.get(memberId);
        if (m == null) {
            System.out.println("Member not found.");
            return;
        }

        b.markAsReturned();
        m.returnIssuedBook(bookId);
        saveToFile();

        System.out.println("Book " + bookId + " returned by member " + memberId + ".");
    }

    public void searchBooks() {
        System.out.println("Search by:");
        System.out.println("1. Title");
        System.out.println("2. Author");
        System.out.println("3. Category");
        System.out.print("Enter choice: ");
        int choice = readInt();

        System.out.print("Enter search keyword: ");
        String keyword = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        for (Book b : books.values()) {
            String field = "";
            if (choice == 1) field = b.getTitle();
            else if (choice == 2) field = b.getAuthor();
            else if (choice == 3) field = b.getCategory();
            else {
                System.out.println("Invalid choice.");
                return;
            }

            if (field.toLowerCase().contains(keyword)) {
                b.displayBookDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for the given search.");
        }
    }

    public void sortBooks() {
        if (books.isEmpty()) {
            System.out.println("No books to sort.");
            return;
        }

        List<Book> list = new ArrayList<>(books.values());

        System.out.println("Sort Books by:");
        System.out.println("1. Title (Comparable)");
        System.out.println("2. Author (Comparator)");
        System.out.println("3. Category (Comparator)");
        System.out.print("Enter choice: ");
        int choice = readInt();

        switch (choice) {
            case 1:
                Collections.sort(list); // by title (Comparable)
                break;

            case 2:
                list.sort(new Comparator<Book>() {
                    @Override
                    public int compare(Book a, Book b) {
                        return a.getAuthor().compareToIgnoreCase(b.getAuthor());
                    }
                });
                break;

            case 3:
                list.sort(new Comparator<Book>() {
                    @Override
                    public int compare(Book a, Book b) {
                        return a.getCategory().compareToIgnoreCase(b.getCategory());
                    }
                });
                break;

            default:
                System.out.println("Invalid choice.");
                return;
        }

        System.out.println("Sorted Books:");
        for (Book b : list) {
            b.displayBookDetails();
        }
    }

    // ------------ Menu --------------

    public void mainMenu() {
        int choice;
        do {
            System.out.println("\nWelcome to City Library Digital Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Books");
            System.out.println("6. Sort Books");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1: addBook(); break;
                case 2: addMember(); break;
                case 3: issueBook(); break;
                case 4: returnBook(); break;
                case 5: searchBooks(); break;
                case 6: sortBooks(); break;
                case 7:
                    saveToFile();
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1–7.");
            }

        } while (choice != 7);
    }

    // ------------ Helpers --------------

    private int readInt() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter again: ");
            }
        }
    }
}

// ======================= Main Class ============================
public class CityLibraryApp {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        manager.mainMenu();
    }
}
