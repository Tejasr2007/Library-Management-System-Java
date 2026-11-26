
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.HashSet;

public class Library extends LibraryOperations {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<LibraryMember> members = new ArrayList<>();

    private HashMap<Integer, Book> bookMap = new HashMap<>();

    private LinkedHashMap<Integer, IssueRecord> issueRecords =
            new LinkedHashMap<>();

    private HashSet<Integer> issuedBookIds = new HashSet<>();

    private int nextMemberId = 1001;
    private int nextRecordId = 1;

    // Add Book
    @Override
    public void addBook(Book book) {

        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(book);
        bookMap.put(book.getBookId(), book);

        System.out.println("Book added successfully!");
    }

    // Display Books
    @Override
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
        }
    }

    // Search Book
    public void searchBook(int bookId) {

        Book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book not found!");
        } else {
            book.displayBook();
        }
    }

    // Register Student
    public void registerStudent(String name, String contact,
                                String department, int year) {

        Student student = new Student(
                nextMemberId, name, contact, department, year);

        members.add(student);

        System.out.println("Student registered successfully!");
        System.out.println("Student ID: " + nextMemberId);

        nextMemberId++;
    }

    // Register Faculty
    public void registerFaculty(String name, String contact,
                                String department, String designation) {

        Faculty faculty = new Faculty(
                nextMemberId, name, contact, department, designation);

        members.add(faculty);

        System.out.println("Faculty registered successfully!");
        System.out.println("Faculty ID: " + nextMemberId);

        nextMemberId++;
    }

    // Display Members
    public void displayMembers() {

        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (LibraryMember member : members) {
            member.displayMemberDetails();
        }
    }

    // Search Member
    public void searchMember(int memberId) {

        for (LibraryMember member : members) {

            if (member.getMemberId() == memberId) {
                member.displayMemberDetails();
                return;
            }
        }

        System.out.println("Member not found!");
    }

    // Issue Book
    @Override
    public void issueBook(int bookId, int memberId) {

        Book book = bookMap.get(bookId);
        boolean memberExists = false;

        for (LibraryMember member : members) {

            if (member.getMemberId() == memberId) {
                memberExists = true;
                break;
            }
        }

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!memberExists) {
            System.out.println("Member not found!");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(
                nextRecordId, memberId, bookId);

        issueRecords.put(nextRecordId, record);
        issuedBookIds.add(bookId);

        nextRecordId++;

        System.out.println("Book issued successfully!");
    }

    // Return Book
    @Override
    public void returnBook(int bookId, int memberId) {

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId &&
                record.getMemberId() == memberId &&
                record.isActive()) {

                record.setActive(false);

                Book book = bookMap.get(bookId);

                if (book != null) {
                    book.setAvailableCopies(
                            book.getAvailableCopies() + 1);
                }

                boolean stillIssued = false;

                for (IssueRecord r : issueRecords.values()) {

                    if (r.getBookId() == bookId && r.isActive()) {
                        stillIssued = true;
                        break;
                    }
                }

                if (!stillIssued) {
                    issuedBookIds.remove(bookId);
                }

                System.out.println("Book returned successfully!");
                return;
            }
        }

        System.out.println("No active issue record found!");
    }

    // Display Issue Records
    public void displayIssuedRecords() {

        if (issueRecords.isEmpty()) {
            System.out.println("No issue records available.");
            return;
        }

        for (IssueRecord record : issueRecords.values()) {
            record.displayRecord();
        }
    }

    // Library Report
    public void libraryReport() {

        System.out.println("\n===== LIBRARY REPORT =====");

        System.out.println("Total Books: " + books.size());
        System.out.println("Total Members: " + members.size());
        System.out.println("Total Issue Records: " + issueRecords.size());
        System.out.println("Unique Issued Book IDs: " + issuedBookIds.size());

        int totalCopies = 0;

        for (Book book : books) {
            totalCopies += book.getAvailableCopies();
        }

        System.out.println("Available Book Copies: " + totalCopies);

        System.out.println("==========================");
    }
}
