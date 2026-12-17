// 680610827 Teeraphart Promjit

public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    // Add new private fields:
    private String bloodGroup;
    private String phoneNumber;


    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        // TODO: Initialize fields with validation
        this.id = id;
        this.name = name;
        if (birthYear <= 2026) this.birthYear = birthYear; // Check birthYear must leaser than present year
        else this.birthYear = 2000; // assume that default birthday is 2000
        // Consider: What makes a valid birthYear? What are valid ranges for height and weight?
        if (30 <= height && height <= 300) this.height = height; // Thai height range 30-300 cm
        else this.height = 160; // average Thai height
        if (0.5 <= weight && weight <= 500) this.weight = weight; // Thai weight range 0.5-500 kg
        else this.weight = 60; // average Thai weight
        if (bloodGroup == "A" || bloodGroup == "B" || bloodGroup == "AB" || bloodGroup == "O") this.bloodGroup = bloodGroup; // Filter bloodGroup A,B,AB,O
        else this.bloodGroup = "O"; // averge blood O is the most bloodGroup
        if (phoneNumber.matches("\\d{3}-\\d{3}-\\d{4}")) this.phoneNumber = phoneNumber; // Filter phoneNumber format for 000-000-0000
        else this.phoneNumber = "000-000-0000"; // assume that default phoneNumber is 000-000-0000
    }

    public Patient() {
        // if nothing is provideed, id = 999, name is "Unknown", yob = 2026, height = 160, weight = 0, bloodGroup = O, phoneNumber = 000-000-0000
        this(999, "Unknow", 2026, 160,60 , "O" , "000-000-0000");
    }

    public int getId() {
        return this.id;
    }

    public String  getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int getAge(int currentYear) {
        // TODO: Validate that currentYear is NOT less than publicationYear.
        // If valid, calculate and return the age.
        if ( currentYear > 0 && currentYear > this.birthYear ) { // Checking Negative currentYear and Negative currentYear - this.birthYear
            return currentYear - this.birthYear ;
        // If invalid, return -1 (do not use System.out.println).
        } else {
            return -1;
        }
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber + "\n";
    }

    // Add method getBMI, BMI is calculated using the formula:
    public double getBMI() {
        double height = this.height / 100.0; // convert cm to m
        double BMI = this.weight  / ( height * height ); // BMI = weight (in kg) / ((height (in m))^2)
        return BMI;
    }
}
