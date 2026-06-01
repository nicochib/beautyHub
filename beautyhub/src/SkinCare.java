public class SkinCare extends Item {

    private String Brand;
    private String Type;
    private String SkinType;

    public SkinCare(String title, String Brand, String Type, String SkinType, Member donatedBy ) {
        super(title, donatedBy);
        this.Brand = Brand;
        this.Type = Type;
        this.SkinType = SkinType;
    }

    @Override
    public void DisplayDetails() {
        System.out.println("Skincare Product: " + title);
        System.out.println("Brand: " + Brand);
        System.out.println("Type " + Type);
        System.out.println("Skin Type: " + SkinType);
        System.out.println("Available" + isAvailable);
        



    }

}
