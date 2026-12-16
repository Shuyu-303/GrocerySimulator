public class Person {
    //Welcome to the person class. If you're doing this class, lucky you it's the easiest one.
    //It acts as the parent to Customer and Employee. Honestly its pretty optional

    private String name;
    private int age;
    private int cleanliness;

    public Person() {
        this.name = "Unknown";
        this.age = 25;
        this.cleanliness = 5;
    }

    public Person(String name, int age, int cleanliness) {
        this.name = name;
        this.age = age;
        this.cleanliness = cleanliness;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String n) {
        this.name = n;
    }

    public void setAge(int a) {

        this.age = a;
    }

    public void setAge() {
        //Sets the age of the person
        this.age = (int) (Math.random() * 83) + 18; // ADDED: Assigns a default random adult age (18-100)
    }

    public int getCleanliness() {
        return cleanliness;
    }

    public void setCleanliness(int c) {
        this.cleanliness = c;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Cleanliness: " + cleanliness + "/10)";
    }
}

