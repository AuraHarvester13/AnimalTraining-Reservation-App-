public class Monkey extends RescueAnimal{
    
    //Instance variable for Monkey
    private String species;
    private double tailLength;
    private double height;
    private double bodyLength;

    //6 allowed monkey species
    private static final String[] monkeySpecies = {"capuchin", "guenon", "macaque", "marmoset", "squirrel monkey", "tamarin"};

    //Monkey specific constructors set blank/zero
    public Monkey() {
        super();
        this.species = "";
        this.tailLength = 0;
        this.height = 0;
        this.bodyLength = 0;
    }

    //Full constructors- inherited and monkey-specific attributes
    public Monkey(String name, String species, String gender, String age,
    String weight, double tailLength, double height, double bodyLength, String acquisitionDate, String acquisitionCountry,
	String trainingStatus, boolean reserved, String inServiceCountry) {
        super();
        setName(name);
        setSpecies(species); //fix from breed to species for monkey class
        setGender(gender);
        setAge(age);
        setWeight(weight);
        setTailLength(tailLength); //add taillength
        setHeight(height); //add height
        setBodyLength(bodyLength); //add body length
        setAcquisitionDate(acquisitionDate);
        setAcquisitionLocation(acquisitionCountry);
        setTrainingStatus(trainingStatus);
        setReserved(reserved);
        setInServiceCountry(inServiceCountry);
        setAnimalType("Monkey"); //set animal type to monkey instead of dog
    }

    //Mutators
    //sets monkey species if it matches allowed list
    public void setSpecies(String species) {
        for(int i = 0; i < monkeySpecies.length; i++) {
            if (monkeySpecies[i].equalsIgnoreCase(species)) { //checks if species in monkeySpecies
                this.species = monkeySpecies[i];
                return; //species valid         
            }
        }
        System.out.println("Invalid Species"); //Invalid if no match after loop
    }

    // Sets tail length
    public void setTailLength(double tailLength) {
        this.tailLength = tailLength;
    }

    // sets height
    public void setHeight(double height) {
        this.height = height;
    }

    // sets body length
    public void setBodyLength(double bodyLength) {
        this.bodyLength = bodyLength;
    }

    //Accesors

   // Returns monkey species
    public String getSpecies() {
        return species;
    }

    // Returns tail length
    public double getTailLength() {
        return tailLength;
    }

    // returns height
    public double getHeight() {
        return height;
    }

    // returns body length
    public double getBodyLength() {
        return bodyLength;
    }

}