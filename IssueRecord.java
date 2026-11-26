
public class IssueRecord {

    private int recordId;
    private int memberId;
    private int bookId;
    private boolean active;

    public IssueRecord(int recordId, int memberId, int bookId) {
        this.recordId = recordId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.active = true;
    }

    public int getRecordId() {
        return recordId;
    }

    public int getMemberId() {
        return memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void displayRecord() {
        System.out.println("Record ID: " + recordId);
        System.out.println("Member ID: " + memberId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Status: " + (active ? "Issued" : "Returned"));
        System.out.println("----------------------------");
    }
}
