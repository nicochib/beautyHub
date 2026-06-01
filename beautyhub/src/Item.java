public abstract class Item {

    protected String title; 
    protected Member donatedBy;
    protected Member borrowedBy;
    protected boolean isAvailable;

    public Item(String title , Member donatedBy) {
        this.title = title;
        this.donatedBy = donatedBy;
        this.isAvailable = true;
    
    }
    public boolean isAvailable(){
        return isAvailable;
    }

    public void lendTo(Member member){
        if (isAvailable) {
            borrowedBy = member;
            isAvailable = false;
        }
    }

    public void returnItem(){
        borrowedBy =  null;
        isAvailable = true;
    }

    public String getTitle(){
        return title;
    }

    public abstract void DisplayDetails();
}



