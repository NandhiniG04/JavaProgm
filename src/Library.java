import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<String, LibraryItem> items=new HashMap<>();

    public void addItem(LibraryItem item) {
        items.put(item.id, item);
    }
    public LibraryItem findItem(String id) {
        return items.get(id);
    }
    public void displayAllItems() {
        System.out.println("\n Library Items");

        for (LibraryItem item : items.values()) {
            System.out.println(item.displayInfo());
        }
    }
}
