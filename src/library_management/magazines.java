package library_management;

public class magazines extends library_items {
    protected String issue_number;

    protected magazines(String item_id,String tittle,String issue_number){
        super(item_id,tittle);
        this.issue_number=issue_number;
    }

    @Override
    public void show_details(){
        System.out.println("ITEM ID :"+item_id+"\n"+"TITTLE :"+tittle+"\n"+"AVAILABLE"+is_available );
        System.out.println("--------");
    }
}
