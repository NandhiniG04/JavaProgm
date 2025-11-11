public class ConcreteClass extends LibraryItem implements Borrowable  {
    String author;
    String borrowedBy;

    ConcreteClass(String id, String title,boolean isAvailability,String author) {
        super(id,title,isAvailability);
        this.author=author;
        this.borrowedBy=null;
    }
    @Override
    public void borrowItem(String userId) throws BookNotAvailableException {
        if(!isAvailable)
        {
            throw new BookNotAvailableException(title+" Book is not available");
        }
        isAvailable=false;
        borrowedBy=userId;
        System.out.println(userId+ " borrowed "+title);
    }
    @Override
    public void returnItem(String userId) throws InvalidReturnException{
        if(borrowedBy==null || !borrowedBy.equals(userId))
        {
            throw new InvalidReturnException("Invalid return attempt by user: " + userId);
        }
        isAvailable=true;
        borrowedBy=null;
        System.out.println(userId+ " returned "+title);
    }
    @Override
    String displayInfo()
    {
        return id + " | " + title + " | Author: " + author + " | Available: " + isAvailable;
    }

}
