public abstract class LibraryItem {
    String id;
    String title;
    boolean isAvailable;

    LibraryItem(String id, String title, boolean isAvailable) {
        this.id = id;
        this.title = title;
        this.isAvailable = isAvailable;
    }
    abstract String  displayInfo();
}
