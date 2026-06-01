import java.util.List;

public class FitnessItem extends Item {
    private String equiptmentBrand;
    private String difficultyLevel;
    private List<String> supportedWorkouts;

    public FitnessItem(String title, String equiptmentBrand, 
                       String difficultyLevel, List<String> Workouts, 
                       Member donatedBy) {

        super(title, donatedBy);
        this.equiptmentBrand = equiptmentBrand;
        this.difficultyLevel = difficultyLevel;
        this.supportedWorkouts = Workouts; 
    }

    @Override
    public void DisplayDetails(){
        System.out.println("Fitness Item:" + title);
        System.out.println("Brand:" + equiptmentBrand);
        System.out.println("Difficulty:" + difficultyLevel);
        System.out.println("Workouts:" + supportedWorkouts);
        System.out.println("Available:" + isAvailable);
    }

    
}
