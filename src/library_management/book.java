package library_management;

public class book extends library_items {
    protected author author;

    protected book(String item_id,String tittle,author author){
        super(item_id,tittle);
        this.author=author;
    }

    @Override
    protected void show_details(){
        System.out.println("ITEM ID :"+item_id+"\n"+"TITTLE :"+tittle+"\n"+"AUTHOR NAME: "+author.getName() );
        System.out.println("--------");
    }
    public void author_details(){
        author.get_details();
    }
}
