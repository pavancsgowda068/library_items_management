package library_management;

public abstract   class library_items {
    protected String item_id;
    protected String tittle;
    protected boolean is_available;

    protected library_items(String item_id, String tittle){
        this.item_id=item_id;
        this.tittle=tittle;
        is_available=true;
    }
    protected void availability(){
        System.out.println(is_available);
    }

    protected void borrow_item(){
        if(is_available){
            System.out.println("*** BORROWED THE item:"+tittle+"***");
            is_available=false;
            return;
        }
        System.out.println(tittle+" OUT OF STOCK");
        System.out.println("***SORRY YOU CANNOT BORROW***");
    }
    protected void return_item(){
        is_available=true;
        System.out.println("***RETURN SUCCESSFULL***");
        System.out.println("***RETURNED ITEM DETAILS");
        show_details();
    }
    protected void show_details(){
        System.out.println("ITEM ID :"+item_id+"\n"+"TITTLE :"+tittle+"\n"+"AVAILABLE"+is_available );
        System.out.println("------------");
    }

    @Override
    public String toString() {
        return tittle;
    }
}
