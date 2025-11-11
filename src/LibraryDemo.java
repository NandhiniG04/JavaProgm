public class LibraryDemo {
    public static void main(String[] args) {
        try
        {
            Library library = new Library();

            ConcreteClass book1 = new ConcreteClass("101", "Wings of Fire", true, "A.P.J. Abdul Kalam");
            ConcreteClass book2 = new ConcreteClass("102", "Harry Potter", true, "J.K. Rowling");

            library.addItem(book1);
            library.addItem(book2);

            library.displayAllItems();
            book1.borrowItem("User1");

            try
            {
                book1.borrowItem("User2");
            }
            catch(BookNotAvailableException e)
            {
                System.out.println(e.getMessage());
            }
            try
            {
                book1.returnItem("User2");
            }
            catch (InvalidReturnException e)
            {
                System.out.println(e.getMessage());
            }
            book1.returnItem("User1");
            library.displayAllItems();

        }catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
