package library_management;

public class library implements bookoperation{
   private ArrayList<library_items> book=new ArrayList<library_items>();
    int book_count=0;

    @Override
    public void addbook(book book){
       this.book.add(book);
            book_count++;
            System.out.println("item is successfully added to library is "+book.tittle);
    }

    @Override
    public void removebook(String items_id) {
        for (library_items items:book){
            if (items.item_id.equals(items_id)){
                book.remove(items);
                book_count--;
            }
        }
    }

    @Override
    public void display() {
       System.out.println("Number of books in library is: "+book_count);
        System.out.println("Details of the book we have in library is");
        for (library_items items:book){
           items.show_details();
            }
    }
}
