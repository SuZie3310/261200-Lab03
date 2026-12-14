public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height; // in cm
    private double weight; // in kg
    private String bloodGroup;
    private String phoneNumber;

    // Default constructor chained to full constructor
    public Patient() {
        this(0, "Unknown", 2000, 1.0, 1.0, "O", "000-000-0000");
    }

    // Basic constructor chained to full constructor
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "O", "000-000-0000");
    }

    // Full constructor with validation
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        setId(id);
        setName(name);
        setBirthYear(birthYear);
        setHeight(height);
        setWeight(weight);
        setBloodGroup(bloodGroup);
        setPhoneNumber(phoneNumber);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID cannot be negative.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        this.name = name.trim();
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        if (birthYear < 1900 || birthYear > 2026) {
            throw new IllegalArgumentException("Birth year must be between 1900 and 2026.");
        }
        this.birthYear = birthYear;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than 0 cm.");
        }
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0 kg.");
        }
        this.weight = weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        if (bloodGroup == null || bloodGroup.trim().isEmpty()) {
            throw new IllegalArgumentException("Blood group cannot be null or blank.");
        }
        String normalized = bloodGroup.trim().toUpperCase();
        if (!normalized.matches("^(A|B|AB|O)[+-]?$")) {
            throw new IllegalArgumentException("Invalid blood group: " + bloodGroup);
        }
        this.bloodGroup = normalized;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or blank.");
        }
        String cleaned = phoneNumber.trim();
        if (!cleaned.matches("^[0-9+\\-\\s()]{7,20}$")) {
            throw new IllegalArgumentException("Invalid phone number format: " + phoneNumber);
        }
        this.phoneNumber = cleaned;
    }

    // Calculates BMI using height in cm converted to meters
    public double getBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    @Override
    public String toString() {
        return String.format(
                "Patient[id=%d, name='%s', birthYear=%d, height=%.1f cm, weight=%.1f kg, bloodGroup='%s', phoneNumber='%s', bmi=%.2f]",
                id, name, birthYear, height, weight, bloodGroup, phoneNumber, getBMI()
        );
    }
}