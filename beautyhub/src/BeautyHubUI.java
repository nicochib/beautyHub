import java.util.Scanner;

import java.util.List;


public class BeautyHubUI {

    private List<Member> members;
    private List<Item> allItems; 
    private Scanner scanner; 

    public BeautyHubUI(List <Member> members, List<Item> allItems) {
        this.members = members;
        this.allItems = allItems;
        this.scanner = new Scanner(System.in); 


    }
    public void start(){
        System.out.println("=== Welcome to the beauty hub! ===");

        Member currentUser = loginOrCreateAccount();

        if (currentUser == null) {
            System.out.println("Existing User. Goodbye!");
            return ;
        
        }
        boolean running = true ;
        while (running) {
            System.out.println("\n --- MENU ---");
            System.out.println("1. Search items");
            System.out.println("2. Borrow items");
            System.out.println("3. Return items ");
            System.out.println("4. Donate items");
            System.out.println("5. View borrowed items");
            System.out.println("6. Log out");

            System.out.println("Enter your desired option:");;
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                
                case 1 -> searchItems();
                case 2 -> borrowItem(currentUser);
                case 3 -> returnItem(currentUser);
                case 4 -> donateItem(currentUser);
                case 5 -> viewBorrowed(currentUser);
                case 6 -> {
                    running = false;
                    System.out.println("You have now Logged out. SEE YA " + currentUser.getFirstName() + "!" );
                }
                default -> System.out.println("What you have chosen is invalid, Please try again. ");
            }
        }

    }

    //Search item
private void searchItems(){
    System.out.println("Please enter the desired item you would like to Search: ");
    String keyword = scanner.nextLine();

    boolean found = false;

    System.out.println( "==== SEARCH ITEMS ====");
    for (Item item: allItems) {
        if (item.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
            item.DisplayDetails();
            System.out.println();
            found = true;

        }

    }
    if (!found) {
        System.out.println("Sorry :( No Items found for \"" + keyword + "\"");
    }

}

    private Member loginOrCreateAccount(){
        System.out.println("Would you like to (option 1:) Create an Account or (Option 2:) Login to an existing Account?");
        String input = scanner.nextLine();

        if (input.equals("2")) {
            System.out.println("Please enter your Email: ");
            String email = scanner.nextLine();
            System.out.println("Please enter your Password: ");
            String password = scanner.nextLine();

            for (Member m: members) {
                if (m.getEmail().equalsIgnoreCase(email) && m.getPassword().equals(password)) {
                    System.out.println("Welcome back, " + m.getFirstName() + "!");
                    return m; 
                }

            }
            // add login limit if wrong password exceeds 3 trys, account locked (future update)
            System.out.println("invalid email or Password, Please try again");
            return null;

        }   else if (input.equals("1")) {
            System.out.println("Please enter your First Name: ");
            String FirstName = scanner.nextLine();
            System.out.println("Please enter your Last Name: ");
            String LastName = scanner.nextLine();
            System.out.println("Please enter your Email: ");
            String email = scanner.nextLine();
            System.out.println("Please enter your Address : ");
            String Address = scanner.nextLine();
            System.out.println("Please Create a Password: "); // add restrictions in the future 
            String password = scanner.nextLine();

            Member newMember = new Member(FirstName, LastName, email, Address, password);
            members.add(newMember);
            System.out.println("Your Account has been created Successfully!! Welcome to the Beauty hub " + FirstName + "!");
            return newMember;

        }   else {
            System.out.println("invalid choice.");
            return null;
        }

    }
//borrow item
private void borrowItem(Member user){
    System.out.println("Please enter the desired item you would like to borrow: ");
    String title = scanner.nextLine();

    Item itemToBorrow = null;
    for (Item item: allItems) {
        if (item.getTitle().equalsIgnoreCase(title)) {
            itemToBorrow = item;
            break;

        }

    }
    if (itemToBorrow == null) {
        System.out.println("Item not found :(");
    } else {
        user.borrowItem(itemToBorrow);

    }

}
//return item
private void returnItem(Member user){
    System.out.println("Please enter the exact title of the item you would like to return: ");
    String title = scanner.nextLine();

    Item itemToReturn = null;
    for (Item item: user.getBorrowedItems()) {
        if (item.getTitle().equalsIgnoreCase(title)) {
            itemToReturn = item;
            break;

        }

    }
    if (itemToReturn == null) {
        System.out.println("You are currently not borrowing this item. ");
    } else {
        user.returnItem(itemToReturn);
        System.out.println("You have successfully returned: " + itemToReturn.getTitle());

    }

}
//donate item
private void donateItem(Member user){
    System.out.println("what kind of item would you like to donate? (Option 1:) A fitness item  or (Option 2:) a Beauty Product ");
    String type = scanner.nextLine();

    System.out.println("Please Enter the title of the item you're donating:");
    String title = scanner.nextLine();

    if (type.equals("1")) {
        System.out.println("Please enter the Brand Name: ");
        String Brand = scanner.nextLine();
        System.out.println("Please enter the Shade/type of product ");
        String shade = scanner.nextLine();
        System.out.println("Please enter the Category ");
        String Category = scanner.nextLine();

        BeautyProduct product = new BeautyProduct(title, Brand, shade, Category, user);
        allItems.add(product);
        user.donateItem(product);

    } else if (type.equals("2")) { //mke more user friendly 
        System.out.println("Please enter the Brand Name: ");
        String Brand = scanner.nextLine();
        System.out.println("Please Enter the difficulty level: ");
        String difficulty = scanner.nextLine();
        System.out.println("Please enter Supported workouts: ");
        String WorkoutsInput = scanner.nextLine();
        List<String> workouts = List.of(WorkoutsInput.split(",\\s*"));

        FitnessItem fitnessItem = new FitnessItem(title, Brand, difficulty, workouts, user);
        allItems.add(fitnessItem);
        user.donateItem(fitnessItem);

    }
    System.out.println("You have successfully donated the item!! ");
}
//view borrowed items
private void viewBorrowed(Member user) {
    if (user.getBorrowedItems().isEmpty()) {
        System.out.println("Hey," + user.getFirstName() + " you're currently not borrowing any items. ");
    } else {
        System.out.println("you're currentky borrowing items:");
        for (Item item: user.getBorrowedItems()) {
            item.DisplayDetails();
            System.out.println();
        }
    }

}


        


}





 