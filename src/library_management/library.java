package library_management;

public class library implements bookoperation{
    private library_items[] book=new library_items[10];
    int book_count=0;

    @Override
    public void addbook(book book){
        if(book_count< this.book.length){
            this.book[book_count]=  book;
            book_count++;
            System.out.println("item is successfully added to library is "+book.tittle);
        }
        else {
            System.out.println("library is full items cannot be added");
        }
    }

    @Override
    public void removebook(String items_id) {
        for(int i=0;i<book_count;i++){
            if(book[i].item_id.equals(items_id)){
                book[i]= book[--book_count];
                System.out.println("book"+ book[0].item_id+" is removed");
                return;
        }
        }
        System.out.println("book not found");
    }

    @Override
    public void display() {
        System.out.println("list of books in library are :");
        for (int i=0;i<book_count;i++){
            System.out.println(book[i].toString());
        }
    }
}
