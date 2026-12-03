
class Book {
    int bookId;
    String title;
    String author;
    double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}

class BookNode {
    Book data;
    BookNode next;

    public BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}

class HistoryNode {
    Book data;
    HistoryNode prev;
    HistoryNode next;

    public HistoryNode(Book data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class SmartLibrarySystem2 {

    // TASK 1: Remove Duplicates from Singly Linked List

    public static BookNode removeDuplicates(BookNode head) {

        BookNode current = head;

        while (current != null && current.next != null) {

            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
    }

    // TASK 2: Recursive Partial Title Search

    public static int searchByTitleRecursive(BookNode head, String query) {

        if (head == null) {
            return 0;
        }

        int count = 0;

        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }

        return count + searchByTitleRecursive(head.next, query);
    }

    // TASK 3: Doubly Linked List - Browsing History

    static class ReadingHistory {

        HistoryNode head;
        HistoryNode tail;

        public void addHistory(Book book) {

            HistoryNode newNode = new HistoryNode(book);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        public boolean removeHistory(int bookId) {

            HistoryNode current = head;

            while (current != null) {

                if (current.data.bookId == bookId) {

                    if (current == head) {
                        head = current.next;
                    }

                    if (current == tail) {
                        tail = current.prev;
                    }

                    if (current.prev != null) {
                        current.prev.next = current.next;
                    }

                    if (current.next != null) {
                        current.next.prev = current.prev;
                    }

                    return true;
                }

                current = current.next;
            }

            return false;
        }

        public void displayForward() {

            HistoryNode current = head;

            System.out.print("History (Forward): ");

            while (current != null) {
                System.out.print(current.data);

                if (current.next != null) {
                    System.out.print(" <-> ");
                }

                current = current.next;
            }

            System.out.println();
        }

        public void displayBackward() {

            HistoryNode current = tail;

            System.out.print("History (Backward): ");

            while (current != null) {
                System.out.print(current.data);

                if (current.prev != null) {
                    System.out.print(" <-> ");
                }

                current = current.prev;
            }

            System.out.println();
        }
    }

    // TASK 4: Stack - Book Return Drop-Box

    static class ReturnStack {

        BookNode top;

        public void returnBook(Book book) {

            BookNode newNode = new BookNode(book);

            newNode.next = top;
            top = newNode;
        }

        public Book processReturn() {

            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }

            Book book = top.data;
            top = top.next;

            return book;
        }

        public Book peekTopReturn() {

            if (top == null) {
                return null;
            }

            return top.data;
        }
    }

    // TASK 5: Queue - Student Reservation Waitlist

    static class ReservationQueue {

        static class QueueNode {
            String studentName;
            QueueNode next;

            public QueueNode(String studentName) {
                this.studentName = studentName;
                this.next = null;
            }
        }

        QueueNode front;
        QueueNode rear;

        public void joinWaitlist(String studentName) {

            QueueNode newNode = new QueueNode(studentName);

            if (front == null) {
                front = newNode;
                rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        public String allocateBook() {

            if (front == null) {
                return null;
            }

            String student = front.studentName;

            front = front.next;

            if (front == null) {
                rear = null;
            }

            return student;
        }

        public void displayWaitlist() {

            QueueNode current = front;

            System.out.print("Current Waitlist: ");

            while (current != null) {

                System.out.print(current.studentName);

                if (current.next != null) {
                    System.out.print(" -> ");
                }

                current = current.next;
            }

            System.out.println();
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        Book b1 = new Book(101, "Data Structures", "Mark", 400);
        Book b2 = new Book(101, "Data Structures", "Mark", 400);
        Book b3 = new Book(102, "Java Basics", "James", 300);
        Book b4 = new Book(103, "Python Guide", "Guido", 600);
        Book b5 = new Book(104, "Database Systems", "Raghu", 500);
        Book b6 = new Book(105, "Computer Networks", "Andrew", 700);

        // TASK 1

        System.out.println("TASK 1: REMOVE DUPLICATES");

        BookNode head = new BookNode(b1);
        head.next = new BookNode(b2);
        head.next.next = new BookNode(b3);
        head.next.next.next = new BookNode(b4);
        head.next.next.next.next = new BookNode(b5);
        head.next.next.next.next.next = new BookNode(b6);

        head = removeDuplicates(head);

        BookNode temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");

        // TASK 2

        System.out.println("\nTASK 2: RECURSIVE SEARCH");

        int result = searchByTitleRecursive(head, "data");

        System.out.println("Total Matches Found: " + result);

        // TASK 3

        System.out.println("\nTASK 3: BROWSING HISTORY");

        ReadingHistory history = new ReadingHistory();

        history.addHistory(b1);
        history.addHistory(b3);
        history.addHistory(b5);

        history.removeHistory(102);

        history.displayForward();
        history.displayBackward();

        // TASK 4

        System.out.println("\nTASK 4: RETURN STACK");

        ReturnStack stack = new ReturnStack();

        stack.returnBook(b1);
        stack.returnBook(b4);
        stack.returnBook(b6);

        System.out.println("Top of Drop-Box: " + stack.peekTopReturn());

        System.out.println("Processed Return: " + stack.processReturn());

        System.out.println("Next Top of Drop-Box: " + stack.peekTopReturn());

        // TASK 5

        System.out.println("\nTASK 5: RESERVATION QUEUE");

        ReservationQueue queue = new ReservationQueue();

        queue.joinWaitlist("Aarav");
        queue.joinWaitlist("Priya");
        queue.joinWaitlist("Rohan");

        System.out.println("Allocated book to: " + queue.allocateBook());

        queue.displayWaitlist();
    }
}
