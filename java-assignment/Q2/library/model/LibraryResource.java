package library.model;

public abstract class LibraryResource {
    private int resourceId;
    private String title;
    private String author;

    public static String libraryName = "University Central Library";
    private static int resourceCount = 0;

    public LibraryResource(int resourceId, String title, String author) {
        this.resourceId = resourceId;
        this.title = title;
        this.author = author;
        resourceCount++;
    }

    public int getResourceId() { return resourceId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    protected String getBasicInfo() {
        return "ID: " + resourceId + ", Title: " + title + ", Author: " + author;
    }

    public abstract double calculateFine(int overdueDays);

    public static void displayTotalResources() {
        System.out.println("Total resources: " + resourceCount);
    }
}
