package library_management;

public class students extends users{
    protected String branch;

    protected students(String name,String id,String branch){
        super(name,id);
        this.branch=branch;
    }

    @Override
    public void borrow(library_items items){
        if(items instanceof book){
            super.borrow(items);
        }
        else {
            System.out.println("STUDENTS CANNOT BORROW MAGAZINES");
        }

    }

}
