import java.util.Random;
import java.util.Scanner;
public class Supermarket {
    //Welcome to the Supermarket class! This is the engine of the game.
    //It holds your money, debt, shelves, backroom stock, employees and mail,
    //and it runs each day at the store.

    private double starRating = 3.0; //Your store starts at 3 stars out of 5
    private int cleanliness = 100; //Your store starts spotless (out of 100)
    private Letter[] mailbox = new Letter[0]; //Your mailbox starts empty
    //You will need more data fields! (name, bank account, day, shelves, debt, employees, daily income/costs...)

    private String name;
    private double bankAccount;
    private static int day = 0;
    private Shelf[] shelves;
    private int debt; // Stored as a negative integer (-50000 means $50,000 owed)
    private Employee[][] employeesHired;
    private double dailyIncome;
    private double dailyCosts;


    private int[] backroomStock = new int[7];

    public static final double APPLE_MARKET_PRICE = 2.99;
    public static final double TOMATO_MARKET_PRICE = 1.99;
    public static final double MILK_MARKET_PRICE = 4.99;
    public static final double HANKS_GIVING_TURKEY_MARKET_PRICE = 9.99;
    public static final double EGGS_MARKET_PRICE = 5.99;
    public static final double POTATO_MARKET_PRICE = 2.99;
    public static final double BREAD_MARKET_PRICE = 4.99;
    // These are all the market prices. You can change them as per your need.

    public static final double APPLE_SUPPLIER_PRICE = 2;
    public static final double TOMATO_SUPPLIER_PRICE = 1;
    public static final double MILK_SUPPLIER_PRICE = 3;
    public static final double HANKS_GIVING_TURKEY_SUPPLIER_PRICE = 7;
    public static final double EGGS_SUPPLIER_PRICE = 4;
    public static final double POTATO_SUPPLIER_PRICE = 1;
    public static final double BREAD_SUPPLIER_PRICE = 4;
    //Supplier prices are what YOU pay BulkMart for stock. Buy low, sell high!

    private static double[] itemPrices = {
            APPLE_MARKET_PRICE,
            TOMATO_MARKET_PRICE,
            MILK_MARKET_PRICE,
            HANKS_GIVING_TURKEY_MARKET_PRICE,
            EGGS_MARKET_PRICE,
            POTATO_MARKET_PRICE,
            BREAD_MARKET_PRICE
    };

    public static final int CUSTOMERS_PER_CASHIER_LEVEL = 5;
    public static final double SELL_BACK_RATE = 0.75;
    public static final int MESS_DIRT = 10;
    public static final double FIT_STAR_PENALTY = 0.1;
    public static final int SHELF_MAINTENANCE = 10;
    public static final int MORTGAGE_PAYMENT = 300;
    public static final int GAME_OVER_DEBT = -100000;
    //These control the day cycle. Feel free to tweak them to make the game easier or harder!

    private static final String[] APPLICANT_NAMES = {"Bob", "Priya", "Carlos", "Mei", "Jamal", "Olga", "Tyler",
            "Fatima", "Anthony", "Shuyu", "Luna", "Delisha", "Chiao", "Joe"};
    //Random names for people who apply for jobs. Add your own!

    public Supermarket(String name) {
        this.name = name;
        this.bankAccount = 1000.0;
        this.debt = -50000;
        this.shelves = createDefaultShelves();
        this.employeesHired = new Employee[Employee.NUM_TYPES][0];
        this.dailyIncome = 0;
        this.dailyCosts = 0;

        // Starter job applications in the mailbox so the player can hire staff on Day 0
        setMailbox(new Letter(this, new Employee("Mr. Lauder", Employee.CASHIER, 1)));
        setMailbox(new Letter(this, new Employee("Priya", Employee.RESTOCKER, 1)));
    }

    private static Shelf[] createDefaultShelves() {
        //Makes and returns the 3 empty shelves the store starts with.
        Shelf[] defaults = new Shelf[3];
        for (int i = 0; i < defaults.length; i++) {
            defaults[i] = new Shelf();
        }
        return defaults;
    }

    public String getName() {
        //Returns the store's name
        return name;
    }

    public double getBankAccount() {
        //Returns how much money the store has
        return bankAccount;
    }

    public static int getDay() {
        //Returns what day it is
        return day;
    }

    public Shelf[] getShelves() {
        //Returns all of the store's shelves
        return shelves;
    }

    public Employee[][] getEmployeesHired() {
        //Returns the 2D array of employees
        return employeesHired;
    }

    public int getDebt() {
        //Returns the debt (it's a negative number, -50000 means you owe 50000)
        return debt;
    }

    public Letter[] getMailbox() {
        //Returns all the letters in the mailbox
        return mailbox;
    }

    public void setName(String name) {
        //Changes the store's name
        this.name = name;
    }

    public void setBankAccount(double bankAccount) {
        //Changes how much money the store has
        this.bankAccount = bankAccount;
    }

    public static void setDay(int day) {
        //Changes what day it is
        Supermarket.day = day;
    }

    public void setShelves(Shelf[] shelves) {
        //Replaces the store's shelves
        this.shelves = shelves;
    }

    public void setEmployeesHired(Employee[][] employeesHired) {
        //Replaces the employees array
        this.employeesHired = employeesHired;
    }

    public void setDebt(int debt) {
        //Changes the debt
        this.debt = debt;
    }

    public void hireEmployee(Employee employee) {
        //Adds an employee to the 2D array.
        //Each row is one type of employee (row 0= cashiers, row 1= restockers...)
        if (employee == null) {
            return;
        }
        int row = employee.getEmployeeType();
        Employee[] oldRow = employeesHired[row];
        Employee[] newRow = new Employee[oldRow.length + 1];
        for (int i = 0; i < oldRow.length; i++) {
            newRow[i] = oldRow[i];
        }
        employee.setDayHired(day);
        newRow[oldRow.length] = employee;
        employeesHired[row] = newRow;
    }

    public void deleteEmployee(Employee e) {
        //Fires an employee.
        //Find them in their row, then make a new row 1 smaller WITHOUT them.
        if (e == null) {
            return;
        }
        int row = e.getEmployeeType();
        Employee[] oldRow = employeesHired[row];
        int index = -1;
        for (int i = 0; i < oldRow.length; i++) {
            if (oldRow[i] == e) {
                index = i;
                break;
            }
        }
        if (index == -1) return;

        Employee[] newRow = new Employee[oldRow.length - 1];
        int j = 0;
        for (int i = 0; i < oldRow.length; i++) {
            if (i != index) {
                newRow[j++] = oldRow[i];
            }
        }
        employeesHired[row] = newRow;
    }

    public Employee[] getEmployeesOfType(int type) {
        //Returns every employee of one type.
        //For example getEmployeesOfType(Employee.JANITOR) returns all your janitors
        if (type < 0 || type >= Employee.NUM_TYPES) {
            return new Employee[0];
        }
        return employeesHired[type];
    }

    public int getNumEmployeesHired() {
        //Counts every employee of every type and returns the total
        int count = 0;
        for (int r = 0; r < employeesHired.length; r++) {
            count += employeesHired[r].length;
        }
        return count;
    }

    public Employee[] getAllEmployees() {
        //Puts every employee from every row into one normal array and returns it.
        //Useful for printing all your employees in a menu.
        Employee[] all = new Employee[getNumEmployeesHired()];
        int idx = 0;
        for (int r = 0; r < employeesHired.length; r++) {
            for (int c = 0; c < employeesHired[r].length; c++) {
                all[idx++] = employeesHired[r][c];
            }
        }
        return all;
    }

    public Employee getRandomEmployee() {
        //Returns a random employee of any type.
        //If you have no employees, return null!
        Employee[] all = getAllEmployees();
        if (all.length == 0) return null;
        return all[(int) (Math.random() * all.length)];
    }

    public Employee getRandomEmployee(int type) {
        //Returns a random employee of ONE type (like a random janitor)
        //If you have none of that type, return null.
        Employee[] list = getEmployeesOfType(type);
        if (list.length == 0) return null;
        return list[(int) (Math.random() * list.length)];
    }

    public void setMailbox(Letter l) {
        //Puts a new letter in the mailbox.
        //Same trick as hiring: make a new array 1 bigger and add the letter at the end.
        if (l == null) return;
        Letter[] updated = new Letter[mailbox.length + 1];
        for (int i = 0; i < mailbox.length; i++) {
            updated[i] = mailbox[i];
        }
        updated[mailbox.length] = l;
        mailbox = updated;
    }

    public void deleteLetter(Letter l) {
        //Throws a letter in the trash (removes it from the mailbox)
        int idx = -1;
        for (int i = 0; i < mailbox.length; i++) {
            if (mailbox[i] == l) {
                idx = i;
                break;
            }
        }
        if (idx == -1) return;

        Letter[] updated = new Letter[mailbox.length - 1];
        int j = 0;
        for (int i = 0; i < mailbox.length; i++) {
            if (i != idx) {
                updated[j++] = mailbox[i];
            }
        }
        mailbox = updated;
    }

    public int getStock(int iType) {
        //Returns how many of an item are in the backroom.
        //Use a switch! If iType is Shelf.APPLE, return the number of apples. Etc
        switch (iType) {
            case Shelf.APPLE:
                return backroomStock[0];
            case Shelf.TOMATO:
                return backroomStock[1];
            case Shelf.MILK:
                return backroomStock[2];
            case Shelf.HANKS_GIVING_TURKEY:
                return backroomStock[3];
            case Shelf.EGGS:
                return backroomStock[4];
            case Shelf.POTATO:
                return backroomStock[5];
            case Shelf.BREAD:
                return backroomStock[6];
            default:
                return 0;
        }
    }

    public void addStock(int iType, int amount) {
        //Adds stock to the backroom.
        //A negative amount should REMOVE stock. addStock(Shelf.MILK, -3) takes 3 milk away
        if (iType >= 0 && iType < backroomStock.length) {
            backroomStock[iType] = Math.max(0, backroomStock[iType] + amount);
        }
    }

    public boolean inStock(int iType, int amount) {
        //Returns true if the backroom has at least that many of the item
        return getStock(iType) >= amount;
    }

    public void stockShelf(int iType, int amount) {
        //Takes stock out of the backroom, but only if you have enough
        if (inStock(iType, amount)) {
            addStock(iType, -amount);
        }
    }

    public int fillShelf(Shelf s, int amount) {
       /*Moves items from the backroom onto a shelf.
       You can't move more than the shelf has room for, or more than the backroom has!
       Return how many items you actually moved.*/
        if (s == null || s.getItemType() == Shelf.BLANK || amount <= 0) {
            return 0;
        }
        int itemType = s.getItemType();
        int spaceLeft = Shelf.MAX_STOCK_PER_SHELF - s.getNumStock();
        int available = getStock(itemType);
        int toMove = Math.min(amount, Math.min(spaceLeft, available));

        if (toMove > 0) {
            stockShelf(itemType, toMove);
            s.setNumStock(s.getNumStock() + toMove);
        }
        return toMove;
    }

    public void emptyShelf(Shelf s) {
        //Moves everything on a shelf back into the backroom. The shelf is now empty.
        if (s == null || s.getItemType() == Shelf.BLANK) return;
        addStock(s.getItemType(), s.getNumStock());
        s.setNumStock(0);
    }

    public void stockAllShelves() {
        //Fills every shelf as much as possible (only shelves that have an item set!)
        //Print what got stocked so the player can see.
        for (Shelf s : shelves) {
            if (s.getItemType() != Shelf.BLANK) {
                int moved = fillShelf(s, Shelf.MAX_STOCK_PER_SHELF);
                if (moved > 0) {
                    System.out.println("Stocked " + moved + " " + Shelf.getItemStr(s.getItemType()) + "(s) onto Shelf " + s.getId() + ".");
                }
            }
        }
    }

    public Customer[] generateCustomers() {
        //Makes today's customers and returns them.
        //More stars = more customers. A dirty store (under 50 cleanliness) scares half of them away!
        //Use Customer.randomType() to pick what kind of customer each one is.
        int count = (int) Math.round(starRating * 4) + (int) (Math.random() * 3);
        if (cleanliness < 50) {
            count = Math.max(1, count / 2);
        }
        Customer[] customers = new Customer[count];
        for (int i = 0; i < count; i++) {
            customers[i] = new Customer(Customer.randomType(starRating));
        }
        return customers;
    }

    public int getCashierCapacity() {
        //Returns how many customers your cashiers can serve today.
        //Each cashier can serve (their level x CUSTOMERS_PER_CASHIER_LEVEL) customers.
        int capacity = 0;
        for (Employee cashier : getEmployeesOfType(Employee.CASHIER)) {
            capacity += cashier.getLevel() * CUSTOMERS_PER_CASHIER_LEVEL;
        }
        return capacity;
    }

    public void customerShops(Customer c, boolean hasCashier) {
        //One customer walks through every shelf and buys stuff (use c.buyItems()).
        //If there's a cashier, they pay and you get the money.
        //If there's no cashier, they put everything back and leave!
        int[] takenPerShelf = new int[shelves.length];
        double cartTotal = 0.0;

        for (int i = 0; i < shelves.length; i++) {
            int before = shelves[i].getNumStock();
            double spent = c.buyItems(shelves[i]);
            takenPerShelf[i] = before - shelves[i].getNumStock();
            cartTotal += spent;
        }

        if (cartTotal > 0) {
            if (hasCashier) {
                addIncome(cartTotal);
                System.out.println(c.getName() + " bought $" + cartTotal + " worth of groceries.");
            } else {
                // Restore items back onto shelves since no cashier could ring them up
                for (int i = 0; i < shelves.length; i++) {
                    shelves[i].setNumStock(shelves[i].getNumStock() + takenPerShelf[i]);
                }
                System.out.println(c.getName() + " left without paying because there were no available cashiers!");
            }
        }
    }

    public void handleTrouble(Customer c) {
        //Checks if the customer made a mess or threw a fit.
        //Mess: a janitor tries to clean it. No janitor (or they fail) cleanliness goes down.
        //Fit: security tries to calm them down. No security (or they fail) = star rating goes down.
        if (c.makeMess()) {
            Employee janitor = getRandomEmployee(Employee.JANITOR);
            if (janitor != null && c.interact(janitor)) {
                System.out.println("Janitor " + janitor.getName() + " cleaned up a mess made by " + c.getName() + ".");
            } else {
                changeCleanliness(-MESS_DIRT);
                System.out.println(c.getName() + " made a mess! Cleanliness dropped to " + cleanliness + "%.");
            }
        }

        if (c.throwsFit()) {
            Employee guard = getRandomEmployee(Employee.SECURITY);
            if (guard != null && c.interact(guard)) {
                System.out.println("Security " + guard.getName() + " calmed down " + c.getName() + ".");
            } else {
                setStarRating(starRating - FIT_STAR_PENALTY);
                setMailbox(new Letter(this, c)); // Sends a customer complaint letter
                System.out.println(c.getName() + " threw a fit! Star rating dropped to " + starRating + ".");
            }
        }
    }

    public void restockWithStockers() {
        //Your restockers refill the shelves from the backroom.
        //Every item they stock uses 1 stamina. When they hit 0 they're too tired
        Employee[] stockers = getEmployeesOfType(Employee.RESTOCKER);
        for (Employee stocker : stockers) {
            for (Shelf s : shelves) {
                if (stocker.getStamina() <= 0) break;
                if (s.getItemType() != Shelf.BLANK && s.getNumStock() < Shelf.MAX_STOCK_PER_SHELF) {
                    int moved = fillShelf(s, stocker.getStamina());
                    stocker.useStamina(moved);
                }
            }
        }
    }

    public void resetStaffStamina() {
        //Refills every employee's stamina for the new day
        for (Employee e : getAllEmployees()) {
            e.resetStamina();
        }
    }

    public void payBills() {
        //Pays the daily bills: every employee's wage, SHELF_MAINTENANCE for each shelf,
        //and the MORTGAGE_PAYMENT (which also lowers your debt).
        //If your bank account goes negative, add what you couldn't pay to your debt!
        double totalWages = 0;
        for (Employee e : getAllEmployees()) {
            totalWages += e.getWage();
        }
        double shelfCost = shelves.length * SHELF_MAINTENANCE;
        int mortgagePaid = Math.min(MORTGAGE_PAYMENT, Math.abs(debt));

        double totalBills = totalWages + shelfCost + mortgagePaid;
        addCost(totalBills);
        debt += mortgagePaid; // Debt is negative, so adding brings it closer to 0

        // If bank account dips below 0, convert overdraft into additional debt
        if (bankAccount < 0) {
            int unpaid = (int) Math.ceil(Math.abs(bankAccount));
            debt -= unpaid;
            bankAccount = 0;
            System.out.println("Overdraft! $" + unpaid + " in unpaid bills was added to your debt.");
        }
    }

    public Employee randomApplicant() {
        //Makes a random employee (random name, level and type) to send a job application
        String randomName = APPLICANT_NAMES[(int) (Math.random() * APPLICANT_NAMES.length)];
        int randomType = (int) (Math.random() * Employee.NUM_TYPES);
        int randomLevel = (int) (Math.random() * 4) + 1;
        return new Employee(randomName, randomType, randomLevel);
    }

    public void openStore() {
        //Runs one full day at the store! In order:
        //1. Next day, reset today's money and everyone's stamina
        //2. Stock all the shelves
        //3. Make today's customers
        //4. Each customer shops, causes trouble, then restockers refill
        //5. Pay the bills and print the day summary
        //6. A new job application arrives in the mail

        day++;
        resetDailyMoney();
        resetStaffStamina();
        System.out.println("\n================ DAY " + day + " ================");

        stockAllShelves();

        Customer[] customers = generateCustomers();
        int capacity = getCashierCapacity();
        int served = 0;
        System.out.println(customers.length + " customer(s) visited " + name + " today (Cashier capacity: " + capacity + ").");

        for (Customer c : customers) {
            boolean canCheckout = served < capacity;
            customerShops(c, canCheckout);
            if (canCheckout) {
                served++;
            }
            handleTrouble(c);
            restockWithStockers();
        }

        // Small cleanliness recovery if janitors still have leftover stamina at closing
        for (Employee janitor : getEmployeesOfType(Employee.JANITOR)) {
            if (janitor.getStamina() > 0) {
                changeCleanliness(janitor.getLevel() * 2);
            }
        }

        payBills();
        printDaySummary();

        setMailbox(new Letter(this, randomApplicant()));
        if (day % 3 == 0 && debt < 0) {
            setMailbox(new Letter(this)); // Loan shark reminder every 3 days
        }
    }

    public boolean isGameOver() {
        //Returns true if your debt has hit GAME_OVER_DEBT.
        return debt <= GAME_OVER_DEBT;
    }

    public static double getPrice(int iType) {
        //Returns the price YOU set for an item (use a switch!)
        //Your prices should start at the market price.
        switch (iType) {
            case Shelf.APPLE:
                return itemPrices[0];
            case Shelf.TOMATO:
                return itemPrices[1];
            case Shelf.MILK:
                return itemPrices[2];
            case Shelf.HANKS_GIVING_TURKEY:
                return itemPrices[3];
            case Shelf.EGGS:
                return itemPrices[4];
            case Shelf.POTATO:
                return itemPrices[5];
            case Shelf.BREAD:
                return itemPrices[6];
            default:
                return 0.0;
        }
    }

    public static void setPrice(int iType, double price) {
        //Changes the price YOU set for an item.
        //Don't let the price be 0 or negative.
        if (price > 0 && iType >= 0 && iType < itemPrices.length) {
            itemPrices[iType] = price;
        }
    }

    public static double getMarketPrice(int iType) {
        //Returns what an item normally sells for (use the MARKET_PRICE constants)
        switch (iType) {
            case Shelf.APPLE:
                return APPLE_MARKET_PRICE;
            case Shelf.TOMATO:
                return TOMATO_MARKET_PRICE;
            case Shelf.MILK:
                return MILK_MARKET_PRICE;
            case Shelf.HANKS_GIVING_TURKEY:
                return HANKS_GIVING_TURKEY_MARKET_PRICE;
            case Shelf.EGGS:
                return EGGS_MARKET_PRICE;
            case Shelf.POTATO:
                return POTATO_MARKET_PRICE;
            case Shelf.BREAD:
                return BREAD_MARKET_PRICE;
            default:
                return 0.0;
        }
    }

    public static double getSupplierPrice(int iType) {
        //Returns what an item costs from BulkMart (use the SUPPLIER_PRICE constants)
        switch (iType) {
            case Shelf.APPLE:
                return APPLE_SUPPLIER_PRICE;
            case Shelf.TOMATO:
                return TOMATO_SUPPLIER_PRICE;
            case Shelf.MILK:
                return MILK_SUPPLIER_PRICE;
            case Shelf.HANKS_GIVING_TURKEY:
                return HANKS_GIVING_TURKEY_SUPPLIER_PRICE;
            case Shelf.EGGS:
                return EGGS_SUPPLIER_PRICE;
            case Shelf.POTATO:
                return POTATO_SUPPLIER_PRICE;
            case Shelf.BREAD:
                return BREAD_SUPPLIER_PRICE;
            default:
                return 0.0;
        }
    }

    public void showInventory() {
        //Prints your bank account and how many of each item are in the backroom
        System.out.println(" --- BACKROOM INVENTORY (Balance: $" + bankAccount + ") ---");
        for (int i = 0; i < backroomStock.length; i++) {
            System.out.println((i + 1) + ". " + Shelf.getItemStr(i) + " | Stock: " + backroomStock[i]
                    + " | Your Price: $" + getPrice(i) + " (Market: $" + getMarketPrice(i) + ")");
        }
    }

    public void printDaySummary() {
        //Prints today's income, costs and profit, then your stats
        double profit = dailyIncome - dailyCosts;
        System.out.println("\n--- DAY " + day + " SUMMARY ---");
        System.out.println("Income: $" + dailyIncome + " | Costs: $" + dailyCosts + " | Net Profit: $" + profit);
        showStats();
    }

    public boolean buyStock(int iType, int amount) {
        //Buys stock at the supplier price. Return false if you can't afford it!
        // This version is for the GUI if you happen to make it
        if (iType < 0 || iType >= backroomStock.length || amount <= 0) return false;
        double totalCost = getSupplierPrice(iType) * amount;
        if (bankAccount < totalCost) {
            return false;
        }
        addCost(totalCost);
        addStock(iType, amount);
        return true;
    }

    public boolean sellStock(int iType, int amount) {
        //Sells stock for SELL_BACK_RATE (75%) of the supplier price. Return false if you don't have enough!
        //(This version is for the GUI buttons also)
        if (iType < 0 || iType >= backroomStock.length || amount <= 0 || !inStock(iType, amount)) {
            return false;
        }
        double refund = getSupplierPrice(iType) * SELL_BACK_RATE * amount;
        addStock(iType, -amount);
        addIncome(refund);
        return true;
    }

    public void buyStock() {
        //The BulkMart buy menu in the console.
        //Show the items and prices, ask what and how many to buy, then buy it. (0 to cancel!)
        Scanner sc = new Scanner(System.in);
        System.out.println(" --- BULKMART WHOLESALE (Balance: $" + bankAccount + ") ---");
        for (int i = 0; i < backroomStock.length; i++) {
            System.out.println((i + 1) + ". " + Shelf.getItemStr(i) + " - Supplier: $" + getSupplierPrice(i) + " (In Backroom: " + backroomStock[i] + ")");
        }
        System.out.print("Enter item number to buy (0 to cancel): ");
        int choice = sc.nextInt();
        if (choice <= 0 || choice > backroomStock.length) return;

        int iType = choice - 1;
        System.out.print("How many " + Shelf.getItemStr(iType) + "(s) to buy? ");
        int qty = sc.nextInt();
        if (buyStock(iType, qty)) {
            System.out.println("Purchased " + qty + " " + Shelf.getItemStr(iType) + "(s)!");
        } else {
            System.out.println("Purchase failed (not enough funds or invalid quantity).");
        }
    }

    public void sellStock() {
        //The BulkMart sell menu in the console.
        //Show your backroom, ask what and how many to sell, then sell it. (0 to cancel!)
        Scanner sc = new Scanner(System.in);
        showInventory();
        System.out.print("Enter item number to sell back at 75% supplier price (0 to cancel): ");
        int choice = sc.nextInt();
        if (choice <= 0 || choice > backroomStock.length) return;

        int iType = choice - 1;
        System.out.print("How many " + Shelf.getItemStr(iType) + "(s) to sell? ");
        int qty = sc.nextInt();
        if (sellStock(iType, qty)) {
            System.out.println("Sold " + qty + " " + Shelf.getItemStr(iType) + "(s)!");
        } else {
            System.out.println("Sale failed (not enough stock or invalid quantity).");
        }
    }

    public double getStarRating() {
        //Returns the star rating
        return starRating;
    }

    public void setStarRating(double rating) {
        //Changes the star rating. Keep it between 1 and 5!
        if (rating < 1.0) {
            this.starRating = 1.0;
        } else if (rating > 5.0) {
            this.starRating = 5.0;
        } else {
            this.starRating = rating;
        }
    }

    public int getCleanliness() {
        //Returns how clean the store is
        return cleanliness;
    }

    public void changeCleanliness(int amount) {
        //Adds to (or takes away from) cleanliness. Keep it between 0 and 100!
        cleanliness += amount;
        if (cleanliness < 0) cleanliness = 0;
        if (cleanliness > 100) cleanliness = 100;
    }

    public double getDailyIncome() {
        //Returns how much money you made today
        return dailyIncome;
    }

    public double getDailyCosts() {
        //Returns how much money you spent today
        return dailyCosts;
    }

    public void addIncome(double amount) {
        //Adds money you made today to your income AND your bank account
        dailyIncome += amount;
        bankAccount += amount;
    }

    public void addCost(double amount) {
        //Adds money you spent today to your costs AND takes it out of your bank account
        dailyCosts += amount;
        bankAccount -= amount;
    }

    public void addShelf() {
        //Adds a new empty shelf to the end of your shelves.
        if (shelves.length >= Shelf.MAX_SHELVES) {
            System.out.println("Maximum shelves (" + Shelf.MAX_SHELVES + ") reached!");
            return;
        }
        int price = Shelf.getNextShelfPrice();
        if (bankAccount < price) {
            System.out.println("Not enough money! Next shelf costs $" + price + ".");
            return;
        }
        addCost(price);
        Shelf[] updated = new Shelf[shelves.length + 1];
        for (int i = 0; i < shelves.length; i++) {
            updated[i] = shelves[i];
        }
        updated[shelves.length] = new Shelf();
        shelves = updated;
        System.out.println("Bought a new shelf for $" + price + "!");
    }

    public void deleteShelf(Shelf s) {
        //Removes a shelf from your shelves (when the player sells it)
        if (s == null || shelves.length <= 1) {
            System.out.println("Cannot sell your last shelf!");
            return;
        }
        int idx = -1;
        for (int i = 0; i < shelves.length; i++) {
            if (shelves[i] == s) {
                idx = i;
                break;
            }
        }
        if (idx == -1) return;

        emptyShelf(s);
        addIncome(s.getBOUGHT_PRICE());

        Shelf[] updated = new Shelf[shelves.length - 1];
        int j = 0;
        for (int i = 0; i < shelves.length; i++) {
            if (i != idx) {
                updated[j++] = shelves[i];
            }
        }
        shelves = updated;
        System.out.println("Sold Shelf " + s.getId() + " and refunded $" + s.getBOUGHT_PRICE() + ".");
    }

    public void resetDailyMoney() {
        //Sets today's income and costs back to 0 for a new day
        dailyIncome = 0;
        dailyCosts = 0;
    }

    public void showStats() {
        //Prints the day, bank account, debt, star rating and cleanliness
        System.out.println("DAY: " + day + " | Balance: $" + bankAccount + " | Debt: $"
                + Math.abs(debt) + " | Stars: " + starRating + "/5.0 | Cleanliness: " + cleanliness + "%");
    }

    public void printShelves(Shelf[] s) {
        //Prints every shelf and how full it is.
        for (int i = 0; i < s.length; i++) {
            String itemName = Shelf.getItemStr(s[i].getItemType());
            int count = s[i].getNumStock();
            StringBuilder bar = new StringBuilder();
            for (int j = 0; j < Shelf.MAX_STOCK_PER_SHELF; j++) {
                bar.append(j < count ? "[#]" : "[ ]");
            }
            System.out.println("Shelf " + (i + 1) + " (" + itemName + ") [" + count + "/"
                    + Shelf.MAX_STOCK_PER_SHELF + "]: " + bar.toString());
        }
    }
}