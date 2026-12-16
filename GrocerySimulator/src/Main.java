import java.util.Scanner;

public class Main {
    //Below is the dialogue for several cutscenes within the game. Delete them if you don't care about cutscenes.
    public static final String[] dialogue1 = {
            "-- In an ICS3U 'Blueprint of an Object' unit at Earl of March Secondary School... --",
            "Mr. Lauder just announced THE Project: A GROCERY SIMULATOR.",
            "You: how am I supposed to code an entire supermarket when I barely understand outputting stuff...?",
            "*You stares blankly at IntelliJ for 45 minutes without typing a single semicolon*",
            "-- As you are struggling at your desk about how to make it, your dad walks in and says --",
            "Dad: Hey kid, guess what? We actually own a grocery store! Wanna check it out for 'research'?",
            "You: Wait, what?! Since when do we own a whole grocery store?!",
            "Dad: Since right now! Here are the keys. Have fun inheriting (ha, like inherit a class) the family business!",
            "You: Dad, why are there only 3 empty shelves and a flashing lightbulb in here...",
            "Dad: Oh yeah, small detail... I'm going on vacation to Hawaii. Bye!",
            "*Money Monster kicks down the automatic sliding doors* ",
            "Money Monster: NOT SO FAST, KID!",
            "Money Monster: Your dad owes me $50,000! And since you're the new 'Supermarket' object, the debt is yours!",
            "Money Monster: I need $300 a day for the mortgage until you pay every cent off!",
            "Money Monster: And if your debt ever hits $100,000, I'll smash your laptop and ask Mr. Lauder to fail your ICS3U project!",
            "You: Gosh darnit... I just wanted a 100 in Computer Science..."
    }; //First cutscene

    public static final String[] dialogue2 = {
            "*Money Monster slow claps from the checkout counter* ",
            "Money Monster: Well, well, well...",
            "Money Monster: $100,000 in debt. Honestly, I didn't even think anyone could manage a store this badly.",
            "Money Monster: Your shelves are empty, your customers are furious, and your bank account is crying.",
            "Money Monster: You didn't just fail to save the family store—you threw a fatal on your own future.",
            "You: Wait! Give me one more day! I swear I was about to restock the Turkeys...",
            "Money Monster: Too late, kid. Hand over the keys—and your Computer.",
            "-- As the Money Monster repossesses the store, your phone buzzes with an email from Mr. Lauder. --",
            "-- Subject: 'ICS3U Project Grade - 0% '. --",
            "Money Monster: I almost pity you... almost. Better luck next semester. GAME OVER."
    }; //Game Over Cutscene (Debt reaches 100000...)

    public static final String[] dialogue3 = {
            "-- As your envelope of $50,000 slides across the ICS Banking counter, a massive weight lifts off your shoulders. --",
            "*Money Monster counts every single bill twice* No way... you actually paid it all off?!",
            "Money Monster: I thought for sure the Karens and daily interest would finish you by Day 10!",
            "You: Never underestimate an Earl of March ICS3U student with a spreadsheet and basic math.",
            "Money Monster: Respect, kid. The debt is officially $0. I'm out of here.",
            "-- The walk back to the store turns from a walk, to a jog, to a full sprint. --",
            "-- You stand outside looking at the glowing store sign you built from scratch. --",
            "-- Your ICS3U project is practically guaranteed a 100% now... but you wonder to yourself: is this what I really want? (probably yes...) --"
    }; //You Win Cutscene

    public static final String[] dialogue4 = {
            "-- You walk up to the front glass and flip the sign on the door so it says CLOSED. --",
            "-- Even though the Money Monster is gone and Mr. Lauder's rubric is completely maxed out, you don't leave. --",
            "-- Instead, you grab a broom, check the backroom stock, and start preparing the shelves for tomorrow. --",
            "You: Honestly... running this chaotic place is kind of fun.",
            "*Dad calls from Hawaii* ",
            "Dad: Yo kid, did the store survive? Need me to come back?",
            "You: Stay in Hawaii, Dad. I've got the cashiers, the stockers, and the prices completely under control.",
            "-- This store is no longer a random Java assignment or a burden left by your dad... --",
            "-- It's become your home...well I guess living in a supermarket is kinda sad... (Endless Mode Unlocked!) --"
    }; //Keep Playing Cutscene

    public static final String[] dialogue5 = {
            "-- You flip the sign on the door so it says CLOSED and count the cash register one last time. --",
            "-- You lock up, hand the keys back to your dad the moment he steps off his flight from Hawaii, and smile. --",
            "Dad: Wait, you're quitting?! You literally turned this place into a goldmine!",
            "You: My 'research' is done, Dad. I have an ICS3U exam to ace and a real life to live.",
            "-- The next morning at Earl of March, you submited your Grocery Simulator. --",
            "-- You smile knowing your hardest days of restocking potatoes and dodging Karens are finally over. --",
            "-- Now what comes next? You think to yourself as you walk out of the school doors... --",
            "-- Maybe you'll do AI day trading, start a tech company, or become a tuk-tuk driver in Cambodia, or you even might take ICS4U...who knows.  --"
    }; //Retiring Cutscene

    //Clear Screen method
    private static void clearScreen() {
        for(int i=0; i<50; i++) {
            System.out.println();
        }
    }

    private static final String ANSI_RESET = "\u001B[0m";
    private static String stickManColour = "\u001B[38;2;255;255;255m";
    private static final String[] STICK_MAN = {
            " O ",
            "/|\\ ",
            "/ \\"
    };

    private static void pressEnter() {
        System.out.println("Press enter to continue...");
        scanner.nextLine();
    }

    private static Supermarket store;
    private static Scanner scanner = new Scanner(System.in);
    private static final double DAILY_INTEREST_RATE = 0.01; // 1% daily interest on remaining debt

    private static void chooseStickManColour() {
        System.out.println("Please enter a colour for YOU! it can be words like red or blue, or also hex code: ");
        String colourInput = scanner.nextLine().trim();
        stickManColour = parseColourToAnsi(colourInput);
        System.out.println("Your colour is set!!! Preview: ");
        for (String row : STICK_MAN) {
            System.out.println(stickManColour + row + ANSI_RESET);
        }
        System.out.println();
    }

    private static String parseColourToAnsi(String s) {
        String c = s.toLowerCase().trim();
        String hex = null;
        if (c.startsWith("#")) {
            hex = c.substring(1);
            } else {
            switch (c) {
                case "pink":   hex = "FF69B4"; break;
                case "hotpink":hex = "FF1493"; break;
                case "red":    hex = "FF3B30"; break;
                case "orange": hex = "FF9500"; break;
                case "yellow": hex = "FFCC00"; break;
                case "gold":   hex = "FFD700"; break;
                case "green":  hex = "34C759"; break;
                case "cyan":   hex = "00FFFF"; break;
                case "blue":   hex = "007AFF"; break;
                case "purple": hex = "AF52DE"; break;
                case "white":  hex = "FFFFFF"; break;
                case "gray":
                    case "grey":   hex = "8E8E93"; break;
                default:       hex = "FFFFFF"; break;
                }
            }
        if (hex.length() == 3) {
            hex = "" + hex.charAt(0) + hex.charAt(0)
            + hex.charAt(1) + hex.charAt(1)
            + hex.charAt(2) + hex.charAt(2);
            }
        try {
            if (hex.length() != 6) {
                return "\u001B[38;2;255;255;255m";
                }
            int r = Integer.parseInt(hex.substring(0, 2), 16);
            int g = Integer.parseInt(hex.substring(2, 4), 16);
            int b = Integer.parseInt(hex.substring(4, 6), 16);
            return "\u001B[38;2;" + r + ";" + g + ";" + b + "m";
            } catch (NumberFormatException e) {
            return "\u001B[38;2;255;255;255m";
            }
    }

    private static void printWithStickMan(String[] leftLines) {
        int totalRows = Math.max(leftLines.length, STICK_MAN.length);
        int stickStartRow = Math.max(0, (leftLines.length - STICK_MAN.length) / 2);
        int padWidth = 55;

        for (int i = 0; i<totalRows; i++) {
            String left;
            if (i < leftLines.length) {
                left = leftLines[i];
            } else {
                left = "";
            }
            StringBuilder row = new StringBuilder(left);
            while (row.length() < padWidth) {
                row.append(" ");
            }
            int stickIndex = i - stickStartRow;
            if (stickIndex >= 0 && stickIndex < STICK_MAN.length) {
                row.append(stickManColour).append(STICK_MAN[stickIndex]).append(ANSI_RESET);
            }
            System.out.println(row.toString());
        }
    }

    //WELCOME TO THE MAIN CLASS. THIS IS WHERE ALL YOUR CLASSES MEET TO CREATE A WORKING PROGRAM.
    public static void main(String[] args) {
        playCutscene(dialogue1);

        chooseStickManColour();

        System.out.print("Enter a name for your grocery store: ");
        String storeName = scanner.nextLine();
        if (storeName.isEmpty()) storeName = "Dad's Grocery";
        store = new Supermarket(storeName);

        boolean wonAlready = false;
        boolean running = true;

        while (running) {
            clearScreen();
            System.out.println("\n=========================================");
            store.showStats();
            store.printShelves(store.getShelves());
            System.out.println("-----------------------------------------");

            String[] mainMenuLines = {
                    "1. Stock Inventory",
                    "2. Check Employees",
                    "3. Check Mail (" + store.getMailbox().length + ")",
                    "4. Open Store",
                    "5. Visit Bank",
            };
            printWithStickMan(mainMenuLines);
            System.out.print("Choose an option(drumroll?): ");

            String input = scanner.nextLine().trim();

            //I guess Mr. Lauder will somehow find this:
            if (input.equalsIgnoreCase("Is Mr. Lauder here?")) {
                clearScreen();
                System.out.println("**************************************************");
                System.out.println("  I WISH YOU ACE THE EXAM AND GET 100% IN ICS3U! ");
                System.out.println("**************************************************");
                System.out.print("\nPress Enter to continue...");
                pressEnter();
                continue;
            }

            if (input.equalsIgnoreCase("TH4NKSGIVING")) {
                clearScreen();
                store.setBankAccount(store.getBankAccount() + 1000000);
                store.setMailbox(new Letter(store, new Employee("Mysterious man", Employee.CASHIER, 10)));
                store.setMailbox(new Letter(store, new Employee("A fish(?", Employee.RESTOCKER, 10)));
                store.setMailbox(new Letter(store, new Employee("A snake", Employee.JANITOR, 10)));
                store.setMailbox(new Letter(store, new Employee("A bird", Employee.SECURITY, 10)));
                System.out.println("CHEAT ACTIVATED: +$1,000,000 cash and Level 10 job applications added!");
                pressEnter();
                continue;
            }

            switch (input) {
                case "1":
                    inventoryMenu();
                    break;
                case "2":
                    employeeMenu();
                    break;
                case "3":
                    mailMenu();
                    break;
                case "4":
                    clearScreen();
                    store.openStore();
                    addDailyInterest();
                    pressEnter();
                    break;
                case "5":
                    bankMenu();
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
                    pressEnter();
                    break;
            }

            if (!wonAlready && store.getDebt() >= 0) {
                wonAlready = true;
                clearScreen();
                playCutscene(dialogue3);
                System.out.print("You paid off the debt! Keep playing (1) or Retire (2)? ");
                String endChoice = scanner.nextLine().trim();
                if (endChoice.equals("2")) {
                    playCutscene(dialogue5);
                    running = false;
                } else {
                    playCutscene(dialogue4);
                    pressEnter();
                }
            }

            if (store.isGameOver()) {
                clearScreen();
                playCutscene(dialogue2);
                System.out.println("GAME OVER! Your debt reached $" + Math.abs(store.getDebt()) + ".");
                running = false;
            }
        }
    }

    private static void playCutscene(String[] lines) {
        System.out.println();
        for (String element : lines) {
            System.out.println(element);
        }
        System.out.println();
    }

    private static void inventoryMenu() {
        boolean back = false;
        while (!back) {
            clearScreen();
            store.showInventory();
            store.printShelves(store.getShelves());
            System.out.println();

            String[] invLines = {
                    "\n1. Buy Stock (BulkMart)",
                    "2. Sell Stock (75% Refund)",
                    "3. Assign Item to Shelf & Stock It",
                    "4. Set Item Selling Price",
                    "5. Buy New Shelf ($" + Shelf.getNextShelfPrice() + ")",
                    "6. Sell a Shelf",
                    "0. Back to Main Menu"
            };
            printWithStickMan(invLines);
            System.out.print("Your Choice is(drumroll? ): ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    clearScreen();
                    store.buyStock();
                    pressEnter();
                    break;
                case "2":
                    clearScreen();
                    store.sellStock();
                    pressEnter();
                    break;
                case "3":
                    clearScreen();
                    Shelf[] shelves = store.getShelves();
                    System.out.print("Which shelf number (1-" + shelves.length + ")🤔? ");
                    int sIdx = Integer.parseInt(scanner.nextLine()) - 1;
                    if (sIdx >= 0 && sIdx < shelves.length) {
                        System.out.println("Items: 1.Apple 2.Tomato 3.Milk 4.Turkey 5.Eggs 6.Potato 7.Bread");
                        System.out.print("Choose item (1-7): ");
                        int item = Integer.parseInt(scanner.nextLine()) - 1;
                        if (item >= 0 && item <= 6) {
                            if (shelves[sIdx].getItemType() != item) {
                                store.emptyShelf(shelves[sIdx]);
                                shelves[sIdx].setItemType(item);
                            }
                            int moved = store.fillShelf(shelves[sIdx], Shelf.MAX_STOCK_PER_SHELF);
                            System.out.println("Shelf " + (sIdx + 1) + " set to " + Shelf.getItemStr(item) + " (" + moved + " added).");
                        }
                    }
                    pressEnter();
                    break;
                case "4":
                    clearScreen();
                    System.out.println("Items: 1.Apple 2.Tomato 3.Milk 4.Turkey 5.Eggs 6.Potato 7.Bread");
                    System.out.print("Choose item to reset price (1-7): ");
                    int pItem = Integer.parseInt(scanner.nextLine() ) - 1;
                    if (pItem >= 0 && pItem <= 6) {
                        System.out.println("Current: $" + Supermarket.getPrice(pItem) + " | Market: $" + Supermarket.getMarketPrice(pItem) + " | Supplier: $" + Supermarket.getSupplierPrice(pItem));
                        System.out.print("Enter new price: $");
                        double newPrice = Double.parseDouble(scanner.nextLine());
                        Supermarket.setPrice(pItem, newPrice);
                        System.out.println("Done! Price updated to " + Supermarket.getPrice(pItem));
                    }
                    break;
                case "5":
                    clearScreen();
                    store.addShelf();
                    pressEnter();
                    break;
                case "6":
                    clearScreen();
                    Shelf[] currentShelves = store.getShelves();
                    System.out.print("Which shelf number to sell (1-" + currentShelves.length + ")? ");
                    int delIdx = Integer.parseInt(scanner.nextLine().trim()) - 1;
                    if (delIdx >= 0 && delIdx < currentShelves.length) {
                        store.deleteShelf(currentShelves[delIdx]);
                    }
                    pressEnter();
                    break;
                case "0":
                    back = true;
                    break;
            }
        }
    }

    private static void employeeMenu() {
        boolean back = false;
        while (!back) {
            clearScreen();
            Employee[] staff = store.getAllEmployees();
            System.out.println("\n--- HIRED EMPLOYEES (" + staff.length + ") ---");
            for (int i = 0; i < staff.length; i++) {
                System.out.println((i + 1) + ". " + staff[i]);
            }
            System.out.println("------------------------------------------------");
            String[] empLines = {
                    "1. Give Raise (Level Up Employee)",
                    "2. Fire Employee",
                    "0. Back to Main Menu"
            };
            printWithStickMan(empLines);
            System.out.print("Your Choice: ");
            String choice = scanner.nextLine();

            if (choice.equals("0")) {
                back = true;
            } else if (staff.length == 0) {
                System.out.println("You have no employees hired! Check your mail for job applications.");
                pressEnter();
            } else if (choice.equals("1")) {
                System.out.print("Employee number to level up: ");
                int idx = Integer.parseInt(scanner.nextLine()) - 1;
                if (idx >= 0 && idx < staff.length) {
                    staff[idx].levelUp();
                    System.out.println(staff[idx].getName() + " leveled up to Level " + staff[idx].getLevel() + "!✨");
                }
                pressEnter();
            } else if (choice.equals("2")) {
                System.out.print("Employee number to fire: ");
                int idx = Integer.parseInt(scanner.nextLine()) - 1;
                if (idx >= 0 && idx < staff.length) {
                    System.out.println("Fired " + staff[idx].getName() + "...😭");
                    store.deleteEmployee(staff[idx]);
                }
                pressEnter();
            } else {
                System.out.println("Seems there is no this option...try again. ");
                pressEnter();
            }
        }
    }

    private static void mailMenu() {
        boolean back = false;
        while (!back) {
            clearScreen();
            Letter[] mail = store.getMailbox();
            System.out.println("\n--- MAILBOX (" + mail.length + ") ---");
            if (mail.length == 0) {
                System.out.println("Your mailbox is empty.");
                pressEnter();
                return;
            }
            for (int i = 0; i < mail.length; i++) {
                System.out.println((i + 1) + ". " + mail[i].getTitle());
            }
            System.out.print("Enter letter number to read (0 to go back): ");
            int idx = Integer.parseInt(scanner.nextLine()) - 1;
            if (idx == -1) {
                back = true;
            } else if (idx >= 0 && idx < mail.length) {
                clearScreen();
                Letter selected = mail[idx];
                System.out.println("-----------------------------------------");
                System.out.println(selected.getMessage());
                System.out.println("-----------------------------------------");
                if (selected.getType() == 2 && selected.getApplicant() != null) {
                    System.out.println("1. Hire " + selected.getApplicant().getName());
                    System.out.println("2. Delete Letter");
                    System.out.println("0. Keep in Mailbox");
                    String action = scanner.nextLine();
                    if (action.equals("1")) {
                        store.hireEmployee(selected.getApplicant());
                        store.deleteLetter(selected);
                        System.out.println("Hired " + selected.getApplicant().getName() + "!");
                        pressEnter();
                    } else if (action.equals("2")) {
                        store.deleteLetter(selected);
                        pressEnter();
                    }
                } else {
                    System.out.print("Delete this letter? (y/n): ");
                    if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                        store.deleteLetter(selected);
                        pressEnter();
                    }
                }
            }
        }
    }

    private static void bankMenu() {
        System.out.println("--- ICS BANKING ---");
        double roundedBal = Math.round(store.getBankAccount()*1000)/100.0;
        System.out.println("Balance: $" + roundedBal + " | Debt Owed: $" + Math.abs(store.getDebt()));
        String[] bankLines = {
                "1. Make a Debt Payment",
                "2. Borrow Cash",
                "0. Back"
        };
        printWithStickMan(bankLines);
        System.out.print("Choice: ");
        String choice = scanner.nextLine();
        if (choice.equals("1")) {
            payDebt();
            System.out.println("Press Enter to continue...");
            scanner.nextLine();
        } else if (choice.equals("2")) {
            borrowCash();
            System.out.println("Press Enter to continue...");
            scanner.nextLine();
        }
    }

    //The bank. The bank is where you pay off your debt or borrow money (add to your debt.)
    //There is no specific class for the bank, however it exists within the program via the main.
    //Here are some methods you may use for the bank.
    private static void payDebt() {
        //pay off you debt. Takes money from your bank account, and then gets rid of some debt.
        int maxPay = (int) Math.min(store.getBankAccount(), Math.abs(store.getDebt()));
        System.out.print("Enter whole dollar amount to pay (Max $" + maxPay + "): $");
        int amount = Integer.parseInt(scanner.nextLine().trim());
        if (amount > 0 && amount <= maxPay) {
            store.setBankAccount(store.getBankAccount() - amount);
            store.setDebt(store.getDebt() + amount); // Debt is negative, so adding reduces owed amount
            System.out.println("Paid $" + amount + " toward debt! Remaining debt: $" + Math.abs(store.getDebt()));
        } else {
            System.out.println("Invalid payment amount.");
        }
    }

    private static void borrowCash() {
        //borrow cash from the bank. You get the cash.. but it adds to your debt
        int maxBorrow = Math.abs(Supermarket.GAME_OVER_DEBT) - Math.abs(store.getDebt());
        System.out.print("Enter whole dollar amount to borrow (Max before bankruptcy: $" + maxBorrow + "): $");
        int amount = Integer.parseInt(scanner.nextLine().trim());
        if (amount > 0 && amount <= maxBorrow) {
            store.setBankAccount(store.getBankAccount() + amount);
            store.setDebt(store.getDebt() - amount);
            System.out.println("Borrowed $" + amount + "! New debt: $" + Math.abs(store.getDebt()));
        } else {
            System.out.println("Invalid borrow amount.");
        }
    }

    private static void addDailyInterest() {
        //multiplies your debt by the interest.
        //you should call this method after or before every day.
        if (store.getDebt() < 0) {
            int interest = (int) Math.round(store.getDebt() * DAILY_INTEREST_RATE);
            store.setDebt(store.getDebt() + interest);
            System.out.println("Daily bank interest added $" + Math.abs(interest) + " to your debt.");
        }
    }
}