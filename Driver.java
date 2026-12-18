import java.util.ArrayList;
import java.util.Scanner;

public class Driver {
    private static ArrayList<Dog> dogList = new ArrayList<Dog>();
    // Instance variables (if needed)
    private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();
    private static String userOption;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        initializeDogList();
        initializeMonkeyList();

        // loop that displays the menu
        do {
            // accepts user input
            displayMenu();
            userOption = scanner.nextLine();

            switch (userOption) {
            case "1":
                intakeNewDog(scanner);
                break;
            case "2":
                intakeNewMonkey(scanner);
                break;
            case "3":
                reserveAnimal(scanner);
                break;
            case "4":
                printAnimals("4");
                break;
            case "5":
                printAnimals("5");
                break;
            case "6":
                printAnimals("6");
                break;
            case "q":
            case "Q":
                System.out.println("Quittiing Application, Goodbye.");
                break;
            default:
                // input validation
                System.out.println("Invalid option. Please choose from 1 to 6 or q to exit.");
                break;
            }
        // loop ends if user types q
        } while (!userOption.equalsIgnoreCase("q"));
    }

    // This method prints the menu options
    public static void displayMenu() {
        System.out.println("\n\n");
        System.out.println("\t\t\t\tRescue Animal System Menu");
        System.out.println("[1] Intake a new dog");
        System.out.println("[2] Intake a new monkey");
        System.out.println("[3] Reserve an animal");
        System.out.println("[4] Print a list of all dogs");
        System.out.println("[5] Print a list of all monkeys");
        System.out.println("[6] Print a list of all animals that are not reserved");
        System.out.println("[q] Quit application");
        System.out.println();
        System.out.println("Enter a menu selection");
    }


    // Adds dogs to a list for testing
    public static void initializeDogList() {
        Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6", "05-12-2019", "United States", "intake", false, "United States");
        Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", false, "United States");
        Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6", "12-12-2019", "Canada", "in service", true, "Canada");

        dogList.add(dog1);
        dogList.add(dog2);
        dogList.add(dog3);
    }


    // Adds monkeys to a list for testing
    //Optional for testing
    public static void initializeMonkeyList() {

    }

    // The input validation to check that the dog is not already in the list
    public static void intakeNewDog(Scanner scanner) {
        System.out.println("What is the dog's name?");
        String name = scanner.nextLine();
        for(Dog dog: dogList) {
            if(dog.getName().equalsIgnoreCase(name)) {
                System.out.println("\n\nThis dog is already in our system\n\n");
                return; //returns to menu
            }
        }
        //Prompt user for dog attributes
        System.out.println("What is the dog's breed?");
        String breed = scanner.nextLine();

        System.out.println("What is the dog's gender?");
        String gender = scanner.nextLine();

        System.out.println("What is the dog's age?");
        String age = scanner.nextLine();

        System.out.println("What is the dog's weight?");
        String weight = scanner. nextLine();

        System.out.println("What is the dog's acquisition date?");
        String acquisitionDate = scanner.nextLine();

        System.out.println("What is the dog's acquisition country?");
        String acquisitionCountry = scanner.nextLine();

        System.out.println("What is the dog's training status?");
        String trainingStatus = scanner.nextLine();
        // ADD TRAINGING STATUS INFO

        System.out.println("The dog is reserved?(true/false)");
        boolean reserved = Boolean.parseBoolean(scanner.nextLine());

        System.out.println("What is the dog's service country?");
        String inServiceCountry = scanner.nextLine();

        // instantiate new dog and add it to list
        Dog newDog = new Dog (name, breed, gender, age, weight, acquisitionDate, acquisitionCountry,
                        trainingStatus, reserved, inServiceCountry);
        dogList.add (newDog);
        //confirms add to list
        System.out.println("\n\n" + name + "has been added.");
    }


    // intakeNewMonkey method
    public static void intakeNewMonkey(Scanner scanner) {
        // check if monkey already exists
        System.out.println("What is the monkey's breed?");
        String name = scanner.nextLine();
        for (Monkey monkey: monkeyList) {
            if(monkey.getName().equalsIgnoreCase(name)) {
                System.out.println("\n\nThis monkey is already in our system\n\n");
                return; //returns to menu
            }
        }

        // Prompt user for monkey attributes
        System.out.println("What is the monkey's species?"); //species checker in monkey class
        String species = scanner.nextLine();

        System.out.println("What is the monkeys's gender?");
        String gender = scanner.nextLine();

        System.out.println("What is the monkeys's age?");
        String age = scanner.nextLine();

        System.out.println("What is the monkey's weight?");
        String weight = scanner. nextLine();

        System.out.println("What is the monkey's tail length?");
        double tailLength = Double.parseDouble(scanner.nextLine());

        System.out.println("What is the monkey's height?");
        double height = Double.parseDouble(scanner.nextLine());

        System.out.println("What is the monkey's body length?");
        double bodyLength = Double.parseDouble(scanner.nextLine());

        System.out.println("What is the monkeys's acquisition date?");
        String acquisitionDate = scanner.nextLine();

        System.out.println("What is the monkey's acquisition country?");
        String acquisitionCountry = scanner.nextLine();

        System.out.println("What is the monkey's training status?");
        String trainingStatus = scanner.nextLine();

        System.out.println("Is this monkey reserved?");
        boolean reserved = Boolean.parseBoolean(scanner.nextLine());

        System.out.println("Which country is this monkey in service?");
        String inServiceCountry = scanner.nextLine();

        //instantiate new monkey and add to list
        Monkey newMonkey = new Monkey(name, species, gender, age, weight, tailLength, height, bodyLength, acquisitionDate, acquisitionCountry,
                                        trainingStatus, reserved, inServiceCountry);
        if (newMonkey.getSpecies() != null) {
            monkeyList.add(newMonkey);
            System.out.println("\n\n" + name + " has been added.");
        }
        
    }

    //  reserveAnimal method
    public static void reserveAnimal(Scanner scanner) {
        //find animal based on type
        System.out.println("Are you looking for a 'monkey' or a 'dog'?");
        String type = scanner.nextLine();

        // find animal based on inServiceCountry
        System.out.println("What is your service country?");
        String serviceCountry = scanner.nextLine();

        //if monkey is chosen
        if (type.equalsIgnoreCase("monkey")) {
            for (Monkey monkey : monkeyList) {
                //check for service country
                if (monkey.getInServiceCountry().equalsIgnoreCase(serviceCountry) && !monkey.getReserved()) {
                    monkey.setReserved(true);
                    System.out.println("\n\nYou have reserved " + monkey.getName());
                    return; //exit to menu
                }
            }

            // no match after loop runs
            System.out.println("\n\nNo available monkeys found");
        }
        // if dog is chosen
        else if (type.equalsIgnoreCase("dog")) {
            for (Dog dog : dogList) {
                //check for service country and available
                if (dog.getInServiceCountry().equalsIgnoreCase(serviceCountry) && !dog.getReserved()) {
                    dog.setReserved(true);
                    System.out.println("\n\nYou have reserved " + dog.getName());
                    return; //exit to menu
                }
            }
            // no match after loop runs
            System.out.println("\n\nNo available dogs found");
        } else {
            System.out.println("Choose a valid animal.");
        }    
    }
    // printAnimals method
    public static void printAnimals(String listType) {
        // 4. dog 5. monkey 6. available 
        if (listType.equalsIgnoreCase("4")) {
            // print list of dogs
            for (Dog dog : dogList) {
                // print animal name, status, acquisition country and reserve status
                System.out.println("\nName: " + dog.getName());
                System.out.println("Status: " + dog.getTrainingStatus());
                System.out.println("Acquisition Country: " + dog.getAcquisitionLocation());
                System.out.println("Reserved: " + dog.getReserved());
            }
            return;
        }
        if (listType.equalsIgnoreCase("5")) {
            // prints list of monkeys
            for (Monkey monkey : monkeyList) {
                // print animal name, status, acquisition country and reserve status
                System.out.print("\n\nName: " + monkey.getName() + "\n\n");
                System.out.print("Status: " + monkey.getTrainingStatus() + "\n\n");
                System.out.print("Acquisition Country: " + monkey.getAcquisitionLocation() + "\n\n");
                System.out.print("Reserved: " + monkey.getReserved() + "\n\n");
            }
            return;
        }
        // print all AVAILABLE animals
        if (listType.equalsIgnoreCase("6")) {
            for  (Dog dog : dogList) {
                // check for fully trained and available
                if (dog.getTrainingStatus().equalsIgnoreCase("in service") && !dog.getReserved()) {
                    // print animal name, status, acquisition country and reserve status
                    System.out.print("\n\nName: " + dog.getName() + "\n\n");
                    System.out.print("Status: " + dog.getTrainingStatus() + "\n\n");
                    System.out.print("Acquisition Country: " + dog.getAcquisitionLocation() + "\n\n");
                }
            }
            //print all AVAILABLE monkeys 
            for (Monkey monkey: monkeyList) {
                //check for training in service status and available
              	if (monkey.getTrainingStatus().equalsIgnoreCase("in service") && !monkey.getReserved()) {
                    // print animal name, status, acquisition country and not reserved
              		System.out.print("\n\nName: " + monkey.getName() + "\n\n");
                    System.out.print("Status: " + monkey.getTrainingStatus() + "\n\n");
                    System.out.print("Acquisition Country: " + monkey.getAcquisitionLocation() + "\n\n");           
                } 
            } 
            return;
        }
    }

}