import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;


public class BeautyHub {
    private List<Item> allItems;
    private List<Member> members;
    
    public BeautyHub() {
        this.allItems = new ArrayList<>();
        this.members = new ArrayList<>();
        preloadItems();
    }

    private void preloadItems() {

        //beauty products
        allItems.add(new BeautyProduct("Fenty Beauty Gloss Bomb Stix" , "Fenty" ,"Fenty glow" ,"Makeup", null));
        allItems.add(new BeautyProduct("Fenty Beauty Gloss Bomb Universal Lip Luminizer" , "Fenty" ,"Fu$$y" ,"Makeup", null));
        allItems.add(new BeautyProduct("Fenty Beauty Plumping Lip Gloss Bomb Heat" , "Fenty" ,"Glass slipper Heat" ,"Makeup", null));
        allItems.add(new BeautyProduct("Fenty Beauty Eaze Drop Blurring Skin Tint" , "Fenty" ,"Shade 19" ,"Makeup", null));
        allItems.add(new BeautyProduct("Fenty Beauty Soft'Lit Naturally Luminous Longwear Foundation" , "Fenty" ,"360" ,"Makeup", null));
        allItems.add(new BeautyProduct("Fenty Beauty We're Even Hydrating Longwear Concealer" , "Fenty" ,"430W" ,"Makeup", null));

        //fitness Products
        allItems.add(new FitnessItem("Yoga Mat", "Nike", "Beginner", Arrays.asList("Yoga", "Pilates"), null));
        allItems.add(new FitnessItem("20KG Barbell Weight Set", "Phoenix Fitness", "Suitable for all levels", Arrays.asList("Strength Training ", "Weightlifting"), null));
        allItems.add(new FitnessItem("Barbell Squat Pad", "Nike", "Suitable for all levels", Arrays.asList("Strength Training", "Strength Training"), null));
        allItems.add(new FitnessItem("Adults Booty Band Resistance Trainers", "MyProtein", "Suitable for all levels", Arrays.asList("Strength Training", "Pilates", "HIIT"), null));
        allItems.add(new FitnessItem("Trekker Walking Poles", "Karrimor", "N/A", Arrays.asList("mountain hikes", "forest walks"), null));
        allItems.add(new FitnessItem("Vail Over Glasses Compatible Anti-Fog UV Protection Ski Goggles", "Nevica", "N/A", Arrays.asList("Skiing"), null));
        allItems.add(new FitnessItem("Yoga Mat", "Nike", "Beginner", Arrays.asList("Yoga", "Pilates"), null));
        allItems.add(new FitnessItem("Pro Dri-FIT Closed Patella Knee Sleeve", "Nike", "Suitable for all levels", Arrays.asList("N/A"), null));

        //SKINCARE
        allItems.add(new SkinCare("The Ordinary Niacinamide 10% + Zinc 1% Oil Control Serum - 30ml","The Ordinary","Serum","oily and blemish-prone skin",null));
        allItems.add(new SkinCare("The Ordinary Glycolic Acid 7% Exfoliating Toner - 100ml","The Ordinary","Toner","most skin types but may not be suitable for sensitive skin",null));
        allItems.add(new SkinCare("ELEMIS Pro-Collagen Rose Cleansing Balm 20g","ELEMIS","Cleansing Balm","sensitive skin.",null));
        allItems.add(new SkinCare("DIOR Capture Le Sérum 50ml","DIOR","Serum","wrinkled",null));
        allItems.add(new SkinCare("Kiehl's Clearly Corrective™ Dark Spot Solution","Kiehl's","Serum","All Skin Types, including Sensitive Skin",null));
        allItems.add(new SkinCare("Anua PDRN 100 Hyaluronic Acid Booster Toner 250ml","Anua","Toner","All Skin Types",null));

    }
    //member management
    public void addMember(Member member) {
        members.add(member);
    }

    public List<Member> getMembers() {
        return members;
    }

    public List<Item> getAllItems() {
        return allItems;
    }
    //donations
    public void donateItem(Member member, Item item ) {
        allItems.add(item);
        member.donateItem(item);
    }

    //Search by key worddsss
    public List<Item> searchByKeyword (String keyword) {
        List<Item> results = new ArrayList<>();
    
        for (Item item : allItems) {
            if (item.getTitle(). toLowerCase().contains(keyword.toLowerCase())) {
                results.add(item);
            }
        }
        return results;
    }

}
