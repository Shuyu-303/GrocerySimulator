public class Shelf {
    //Welcome to the shelf class, this class creates shelf objects.
    public static final int APPLE = 0;
    public static final int TOMATO = 1;
    public static final int MILK = 2;
    public static final int HANKS_GIVING_TURKEY = 3;
    public static final int EGGS = 4;
    public static final int POTATO = 5;
    public static final int BREAD = 6;
    public static final int BLANK = -1;

    public static final int MAX_SHELVES = 20;
    public static final int MAX_STOCK_PER_SHELF = 20;
    //Here are the values that each stockID correlates to! Feel free to change items, add items etc.

    private int id;
    private int itemType;
    private int numStock;
    private int boughtPrice;

    private static int totalShelvesCreated = 0;

    public Shelf() {
        totalShelvesCreated++;
        this.id = totalShelvesCreated;
        this.itemType = BLANK;
        this.numStock = 0;
        this.boughtPrice = getNextShelfPrice();
    }

    public Shelf(int id, int boughtPrice) {
        this.id = id;
        this.itemType = BLANK;
        this.numStock = 0;
        this.boughtPrice = boughtPrice;
        totalShelvesCreated++;
    }


    public int getId() {
        return id;
    }

    public int getItemType() {
        return itemType;
    }

    public static int getMaxShelves() {
        return MAX_SHELVES;
    }

    public int getNumStock() {
        return numStock; // ADDED: Returns current quantity on the shelf
    }

    public static String getItemStr(int i) {
        //Converts the ID of the item (an int) and turns it into the name.
        //For example, if APPLE ID=1, this method should return "apple"
        switch (i) {
            case APPLE: return "Apple";
            case TOMATO: return "Tomato";
            case MILK: return "Milk";
            case HANKS_GIVING_TURKEY: return "Thanksgiving Turkey";
            case EGGS: return "Eggs";
            case POTATO: return "Potato";
            case BREAD: return "Bread";
            default: return "Nothing";
        }
    }

    public static int getNextShelfPrice() {
        //Scales shelf price ($100 base + $50 per existing shelf) to balance store expansion
        return 100 + (totalShelvesCreated * 50);
    }

    public int getBOUGHT_PRICE() {
        return boughtPrice;
    }

    public void setItemType(int iType) {
        this.itemType = iType;
    }

    public void setNumStock(int nStock) {
        //Sets the number of that stock in the shelf.
        //Make sure you can't add more than the shelf can hold!item
        if (nStock < 0) {
            this.numStock = 0;
        } else if (nStock > MAX_STOCK_PER_SHELF) {
            this.numStock = MAX_STOCK_PER_SHELF;
        } else {
            this.numStock = nStock;
        }
    }
}