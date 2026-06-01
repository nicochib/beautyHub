public class BeautyProduct extends Item {

    private String brand;
    private String shadeOrType;
    private String category;

    public BeautyProduct(String title, String brand, String shadeOrType, 
                         String category, 
                         Member donatedBy) {

         super(title, donatedBy);
         this.brand = brand;
         this.shadeOrType = shadeOrType;
         this.category = category;
    }

    @Override 
    public void DisplayDetails() {
        System.out.println("beauty products:" + title);
        System.out.println("Brand:" + brand);
        System.out.println("Type/Shade:" + shadeOrType);
        System.out.println("Category:" + category);
        System.out.println("Available:" + isAvailable);
    }

}
    

