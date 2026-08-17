package library.main;

import library.model.LibraryResource;
import library.model.Book;
import library.model.DigitalResource;
import library.service.Printable;
import library.util.InputValidator;

public class Main {
    public static void main(String[] args) {

        LibraryResource[] resources = new LibraryResource[5];
        resources[0] = new Book(1, "Let Us Java", "Kanetkar");
        resources[1] = new Book(2, "Core Java", "Horstmann");
        resources[2] = new DigitalResource(3, "Java Video Course", "Coursera");
        resources[3] = new Book(4, "Data Structures", "Thareja");
        resources[4] = new DigitalResource(5, "Research Paper", "IEEE");

        int[] overdueDays = {4, 0, 10, 7, 3};

        System.out.println("Library: " + LibraryResource.libraryName);
        System.out.println();

        double totalFine = 0;

        for (int i = 0; i < resources.length; i++) {
            if (InputValidator.isValidResourceId(resources[i].getResourceId())
                    && InputValidator.isValidFineDays(overdueDays[i])) {

                ((Printable) resources[i]).printDetails();

                double fine = resources[i].calculateFine(overdueDays[i]);
                System.out.println("Overdue days: " + overdueDays[i] + ", Fine: " + fine);
                System.out.println();

                totalFine = totalFine + fine;
            }
        }

        System.out.println("Total fine: " + totalFine);
        LibraryResource.displayTotalResources();
    }
}
