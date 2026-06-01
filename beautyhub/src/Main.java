import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class  Main {
public static void main(String[]args) {
    DatabaseHelper.initialiseDatabase();
    //create members
    Member Sarah = new Member("Sarah", "Khan", "SarahKhan@yahoo.co.uk", "11B Baker Street, London", "");
    Member Emma = new Member("Emma", "Tinashe", "EmmaTinashe@gmail.com", "7 Gloginchpile Drive, Wales","");


    BeautyProduct Lipstick = new BeautyProduct("Matte Lipstick", "Fenty", "Fuscia", "Makeup", Sarah);
    
    
    FitnessItem YogaMat = new FitnessItem("Yoga Mat", "Nike", "Beginner", Arrays.asList("Yoga", "Pilates"), Sarah);

    //memeber list
    List<Member> members = DatabaseHelper.loadMembers();
    members.add(Sarah);
    members.add(Emma);

    // donations
    Sarah.donateItem(Lipstick);
    Sarah.donateItem(YogaMat);

    // Display item Details
    System.out.println("=== ITEMS ===");
    Lipstick.DisplayDetails();
    System.out.println();
    YogaMat.DisplayDetails();

    System.out.println("\n=== BORROWING TEST ===");

    // emma tries to borrow items
    Emma.borrowItem(YogaMat);
    
    // Show updated details
    System.out.println();
    YogaMat.DisplayDetails();

    System.out.println("\n=== RETURN TEST ===");

    // Emma return itemy
    Emma.returnItem(YogaMat);

    System.out.println();
    YogaMat.DisplayDetails();
     

    // master list of all items in the hub. 
    List<Item> allItems = new ArrayList<>();
    allItems.add(Lipstick);
    allItems.add(YogaMat);


    // launch the user interface
    BeautyHub hub = new BeautyHub();
    BeautyHubUI ui = new BeautyHubUI(hub.getMembers(),hub.getAllItems());
    ui.start(); //start menu
    //B
}
//search method
    public static List<Item> searchItems (List<Item> allItems, String keyword) {
    List<Item> results = new ArrayList<>();

    for (Item item : allItems) {
        if (item.getTitle(). toLowerCase().contains(keyword.toLowerCase())) {
            results.add(item);
        }
    }
    return results;


}



}

