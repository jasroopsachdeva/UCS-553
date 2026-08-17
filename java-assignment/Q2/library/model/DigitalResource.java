package library.model;

import library.service.Printable;

public class DigitalResource extends LibraryResource implements Printable {

    public DigitalResource(int resourceId, String title, String author) {
        super(resourceId, title, author);
    }

    public double calculateFine(int overdueDays) {
        return overdueDays * 2;
    }

    public void printDetails() {
        System.out.println("Digital -> " + getBasicInfo());
    }
}
