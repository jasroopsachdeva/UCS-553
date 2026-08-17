package library.model;

import library.service.Printable;

public class Book extends LibraryResource implements Printable {

    public Book(int resourceId, String title, String author) {
        super(resourceId, title, author);
    }

    public double calculateFine(int overdueDays) {
        return overdueDays * 5;
    }

    public void printDetails() {
        System.out.println("Book -> " + getBasicInfo());
    }
}
