public class Customer extends Person {
    //Wow! the customer class. This thing is crazy. Have fun, you don't have to follow this 1 for 1. Try out new methods, experiment. As long as it works of course.
    //Or just follow the skeleton, I don't really care
    private int consumerism;
    private int irritability;
    private int type;

    //Constants representing the different type of customers, feel free to add more
    private static final int AVERAGE_JOE = 0;
    private static final int KAREN = 1;
    private static final int HOBO = 2;
    private static final int TROUBLEMAKER = 3;
    private static final int MILLIONAIRE = 4;

    //Here is an example of how you can handle customer creation.
    //The type assigns different stats
    public Customer(int t) {
        super();
        type = t;
        switch (t) {
            case KAREN:
                setName("Karen");
                consumerism = 4;
                irritability = 8;
                setCleanliness(6);
                break;
            case HOBO:
                setName("Homeless Hobo");
                consumerism = 0;
                irritability = 1;
                setCleanliness(2);
                break;
            case TROUBLEMAKER:
                setName("Troublemaker");
                consumerism = 2;
                irritability = 6;
                setCleanliness(0);
                break;
            case MILLIONAIRE:
                setName("Millionaire");
                consumerism = 10;
                irritability = 1;
                setCleanliness(10);
                break;
            default:
                type = AVERAGE_JOE;
                setName("Average Joe");
                consumerism = 5;
                irritability = 2;
                setCleanliness(7);
                break;
        }
        setAge((int) (Math.random() * 100) + 1); //Random age 1-100
    }

    public double buyItems(Shelf s) {
        //This method is pretty complicated, have fun doing it
        //So this method takes in a shelf,
        //And based on:
        //1. The PRICE of the thing in the shelf.
        // >If the PRICE (that you set) is above market price, the customer is discouraged to by.
        // >If the PRICE (that you set) is below market price, the customer is encouraged to by
        //2. The Consumerism of the customer.
        //Now when it buys this stuff, the customer adds the price to their cart, which is just the money you earn when the checkout.
        //Now all of that is pretty complicated, and it's simply how we went about it.
        //Since this is your program, you can handle buying in whatever way makes sense to you.
        //Maybe the customers buy based of how clean your store is, or you store's rating.
        //Who knows. This is the one of infinite ways.

        if (s == null || s.getItemType() == Shelf.BLANK || s.getNumStock() <= 0) {
            return 0.0;
        }

        int itemType = s.getItemType();
        double storePrice = Supermarket.getPrice(itemType);
        double marketPrice = Supermarket.getMarketPrice(itemType);

        double priceRatio = marketPrice / storePrice;
        double buyChance = (consumerism / 10.0) * priceRatio;
        if (Math.random() < buyChance) {
            // Quantity scales with consumerism and discount, capped by available shelf stock
            int desiredQty = Math.max(1, (int) Math.round((consumerism / 3.0) * priceRatio));
            int actualQty = Math.min(desiredQty, s.getNumStock());
            s.setNumStock(s.getNumStock() - actualQty);
            return actualQty * storePrice;
        }
        return 0.0;
    }

    public boolean interact(Employee e) {
        //Okay so this ones pretty complicated too.
        //If the customer throws a fit or makes a mess,
        //It will interact with a the corresponding worker.
        //A janitor will clean the mess, and security will stop the fit.
        //If the interaction is positive, return true, else return false.
        //Once again, this is one of our solutions to the employees and customers interacting
        //Feel free to try something else.
        // Just make sure it works in the end of the day in the terminal/gui.

        if (e == null || e.getStamina() <= 0) {
            return false;
        }
        e.useStamina(2); // Handling a customer incident costs 2 stamina
        double successChance = 0.4 + (e.getLevel() * 0.06); // 46% at lvl 1 up to 100% at lvl 10
        return Math.random() < successChance;
    }

    public static int randomType(double starRating) {
        //This string should do some math to get a random type of Customer
        //Based on your store's star rating (An average of all your stats)
        //Higher star rating equals better customers
        //So a high star rating should make more millionaires and average joes
        //whilst a lower one should make more homeless hoboes and karens

        double roll = Math.random();
        if (starRating >= 4.0) {
            if (roll < 0.30) return MILLIONAIRE;
            if (roll < 0.75) return AVERAGE_JOE;
            if (roll < 0.90) return KAREN;
            return TROUBLEMAKER;
        } else if (starRating >= 2.5) {
            if (roll < 0.10) return MILLIONAIRE;
            if (roll < 0.55) return AVERAGE_JOE;
            if (roll < 0.75) return KAREN;
            if (roll < 0.90) return TROUBLEMAKER;
            return HOBO;
        } else {
            if (roll < 0.25) return AVERAGE_JOE;
            if (roll < 0.50) return KAREN;
            if (roll < 0.75) return TROUBLEMAKER;
            return HOBO;
        }
    }

    public boolean makeMess() {
        //calculates if they should make a mess based on their cleaniless.
        //True = made a mess False == didnt make a mess
        double messChance = (10 - getCleanliness()) * 0.05;
        return Math.random() < messChance;
    }

    public boolean throwsFit() {
        //Same thing as makeMess, but with the irratibility stat instead.
        double fitChance = irritability * 0.05;
        return Math.random() < fitChance;
    }

    public int getConsumerism() {
        //returns the value of the consumerism.
        //More consumerism == more buying.
        return consumerism;
    }

    public int getType() {
        return type;
    }

    public void setConsumerism(int c) {
        // sets the consumerism
        this.consumerism = c;
    }

    public int getIrritability() {
        //Returns the irratibailtiy
        return irritability;
    }

    public void setIrritability(int i) {
        //Sets the irritability
        this.irritability = i;
    }

    public int getCleanliness() {
        //no need to explain
        return super.getCleanliness();
    }

    public void setCleanliness(int c) {
        //same here
        super.setCleanliness(c);
    }
}