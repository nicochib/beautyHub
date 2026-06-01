import java.util.ArrayList;
import java.util.List;


public class Member {

    private String FirstName;
    private String LastName;
    private String email;
    private String address; 
    private String password; //new

    //private so the data structure isnt broken, changes are controlled
    private List<Item> donatedItems = new ArrayList<>();
    private List<Item> borrowedItems = new ArrayList<>();

    private int violations = 0;
    private boolean banned = false;

    public Member(String FirstName,String LastName, String email, String address, String password) 
    {
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.email = email;
        this.address = address;
        this.password = password;
    }

    public String getFullName() {
        return FirstName + " " + LastName;
    }

    public void donateItem(Item Item) {
        donatedItems.add(Item);
    }

    public boolean canBorrow() {
        if (banned) return false;
        int limit = 5;
        return borrowedItems.size() < limit;
        
    }

    public void borrowItem( Item Item) {

        if (banned) {
           System.out.println(getFullName() + " is banned and cannot borrow any items");
           return; 
        }
        if (!canBorrow()) {
            violations++;
            System.out.println(getFullName() + " cannot borrow more items. Violation:" + getViolations());
            if (violations >= 3) {
                banned = true;
                    System.out.println(getFullName() + "has been banned due to repeated violations.");
            }
            return;
        }
        if (!Item.isAvailable()) {
            System.out.println(Item.getTitle() + " is not available right now.");
            return;
        }
        borrowedItems.add(Item);
        Item.lendTo(this);
        System.out.println(getFullName() + " succesfully borrowed " + Item.getTitle());
    }

    public void returnItem(Item Item) {
        borrowedItems.remove(Item);
        Item.returnItem();
        System.out.println(getFullName() + " returned " + Item.getTitle());
    }

    // accessors
    public String getEmail() {
        return email;
    }
    public String getAddress() {
        return address;
    }
    public String getFirstName() {
        return FirstName;
    }
    public String getLastName() {
        return LastName;
    }
    public String getPassword() {
        return password;
    }
    public boolean isBanned() {
        return banned;
    }
    public int getViolations() {
        return violations;
    }
// show borrowed items
    public List<Item> getBorrowedItems() {
    return borrowedItems;
    }

}