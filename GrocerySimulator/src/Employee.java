public class Employee extends Person {
    //Welcome to the Employee class! This class creates employee objects.
    //Employees are People (extends Person), so they already have a name and cleanliness!
    //You will need data fields for level, employee type, stamina and the day they were hired.

    private static int numEmployees = 0;
    public static final int CASHIER = 0;
    public static final int RESTOCKER = 1;
    public static final int JANITOR = 2;
    public static final int SECURITY = 3;
    public static final int NUM_TYPES = 4;
    //Here are the values that each employee type correlates to!
    //These also match the rows in the Supermarket's 2D employee array (row 0= cashiers...)

    public static final int BASE_WAGE = 20;
    public static final int WAGE_PER_LEVEL = 10;
    public static final int STAMINA_PER_LEVEL = 10;
    //These control how much employees cost and how much they can work. Feel free to change them!

    private int employeeType;
    private int level;
    private int stamina;
    private int dayHired;

    public Employee(String name, int employeeType, int level) {
        super(name, (int) (Math.random() * 45) + 18, (int) (Math.random() * 6) + 5);
        this.employeeType = employeeType;
        setLevel(level); // Validates 1-10 range
        this.stamina = getMaxStamina();
        this.dayHired = 0;
        numEmployees++;
    }

    public void setDayHired(int dayHired) {
        this.dayHired = dayHired;
    }

    public int getDayHired() {
        return dayHired;
    }

    public int getLevel() {
        return level;
    }

    public int getNumEmployees() {
        return numEmployees;
    }

    public void setLevel(int l) {
        if (l < 1) {
            this.level = 1;
        } else if (l > 10) {
            this.level = 10;
        } else {
            this.level = l;
        }
    }

    public void levelUp() {
        //Raises the employee's level by 1 (this is the "Give Raise" button)
        //Don't let them go past level 10!
        if (level < 10) {
            level++;
            resetStamina();
        }
    }

    public int getEmployeeType() {
        //Returns the employee type ID
        //For example a janitor should return 2 (JANITOR)
        return employeeType;
    }

    public int getWage() {
        //Returns how much this employee gets paid each day.
        //Higher level = more pay! (BASE_WAGE + WAGE_PER_LEVEL x level)
        //A level 1 employee should cost $30 a day.
        return BASE_WAGE + (WAGE_PER_LEVEL * level);
    }

    public int getMaxStamina() {
        //Returns the most stamina this employee can have.
        //Higher level = more stamina! (STAMINA_PER_LEVEL x level)
        return STAMINA_PER_LEVEL * level;
    }

    public int getStamina() {
        //Returns how much stamina the employee has left today
        return stamina;
    }

    public void useStamina(int amount) {
        //Takes away stamina when the employee works.
        //For example a restocker uses 1 stamina for every item they stock.
        //Don't let stamina go below 0!
        stamina -= amount;
        if (stamina < 0) {
            stamina = 0;
        }
    }

    public void resetStamina() {
        //Refills the employee's stamina back to max (at the start of every day)
        stamina = getMaxStamina();
    }

    public String getTypeStr() {
        //Converts the employee's type (an int) into a name.
        //For example, if the type is 0 (CASHIER), this method should return "cashier"
        switch (employeeType) {
            case CASHIER: return "cashier";
            case RESTOCKER: return "restocker";
            case JANITOR: return "janitor";
            case SECURITY: return "security";
            default: return "employee";
        }
    }

    @Override
    public String toString() {
        //Returns all the employee's info as one String.
        //Use super.toString() to get the name and cleanliness from Person,
        //then add the type, level, wage and stamina!
        return super.toString() + " | Role: " + getTypeStr().toUpperCase()
                + " | Level: " + level + " | Wage: $" + getWage() + "/day"
                + " | Stamina: " + stamina + "/" + getMaxStamina();
    }
}