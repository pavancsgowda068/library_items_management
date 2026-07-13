package library_management;

public class author {
    private String name;
    private String country;
    private int no_books;

    public author(String name,String country,int no_books){
        this.name=name;
        this.country=country;
        this.no_books=no_books;
    }

    public String getName() {
        return name;
    }

    public String get_details(){
        return "Name :"+name+"\n"+"country :"+country+"\n"+"no_of books: "+no_books;
    }
}
