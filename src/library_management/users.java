package library_management;

public class users {
    protected String name;
    protected String id;
    protected int max_borrow_limit;
    protected library_items borrow_items;

    protected users(String name,String id){
        this.name=name;
        this.id=id;
        this.max_borrow_limit=1;
        this.borrow_items=null;

    }

    public void borrow(library_items items){
        if(borrow_items!=null){
            System.out.println("YOU ALREADY BORROWED THE ITEM.PLEASE RETURN IT FIRST");
        }
        else {
            items.borrow_item();
            borrow_items = items;
        }
    }

    protected void show_borrowed_items(){
        if(borrow_items==null){
            System.out.println("YOU HAVE BORROWED NOTHING");
            return;
        }
        System.out.println("BORROWED ITEM DETAILS");
        System.out.println(name+" HAS BORROWED ITEM");
        borrow_items.show_details();
    }
    protected void return_items(){
        if(borrow_items==null){
            System.out.println("YOU HAVE BORROWED NOTHING .THERE IS NOTHING TO RETURNED");
        }
        else {
            borrow_items.return_item();
            borrow_items=null;
        }

    }

}
