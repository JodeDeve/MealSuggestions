
import java.util.Scanner;

public class Meal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ---------- DATA  ----------
        String[] ingNames = {
            "egg",
            "rice",
            "tomato",
            "onion",
            "garlic",
            "hotdog",
            "sardines",
            "noodles",
            "bread",
            "cheese",
            "cabbage",
            "carrot",
            "potato",
            "chicken",
            "corned beef",
            "soy sauce",
            "oil",
            "salt",
            "pepper",
            "vinegar",
            "fish sauce",
            "sugar",
            "calamansi",
            "banana",
            "oats",
            "milk",
            "butter",
            "margarine",
            "mayonnaise",
            "canned tuna",
            "luncheon meat",
            "tocino",
            "pork",
            "ground pork",
            "mung beans",
            "dried fish",
            "eggplant",
            "squash",
            "pechay",
            "malunggay",
            "ginger",
            "spring onion",
            "ketchup"

        };
        double[] ingPrices = {
            10, // egg
            55, // rice
            8, // tomato
            15, // onion
            10, // garlic
            15, // hotdog
            25, // sardines
            15, // noodles
            8, // bread
            12, // cheese
            15, // cabbage
            10, // carrot
            12, // potato
            45, // chicken
            40, // corned beef
            3, // soy sauce
            5, // oil
            10, // salt
            5, // pepper
            10, // vinegar
            15, // fish sauce
            20, // sugar
            5, // calamansi
            15, // banana
            40, // oats
            15, // milk
            56, // butter
            20, // margarine
            15, // mayonnaise
            35, // canned tuna
            56, // luncheon meat
            62, // tocino
            75, // pork
            189, // ground pork
            30, // munggo beans
            15, // dried fish
            10, // eggplant
            15, // squash
            10, // pechay
            5, // malunggay
            3, // ginger
            5, // spring onion
            5 // ketchup
        };

        String[] dishNames = {
            "Fried Egg",
            "Boiled Egg",
            "Scrambled Egg",
            "Onion Omelette",
            "Tomato Omelette",
            "Garlic Fried Rice",
            "Hotdog Fried Rice",
            "Fried Hotdog",
            "Sardines Guisado",
            "Sardines with Egg",
            "Corned Beef Guisado",
            "Corned Beef Omelette",
            "Instant Noodles with Egg",
            "Noodles with Hotdog and Cabbage",
            "Egg Sandwich",
            "Cheese Sandwich",
            "Chicken Adobo",
            "Chicken Vegetable Soup",
            "Sauteed Cabbage and Carrot",
            "Fried Potatoes",
            "Potato Omelette",
            // Additional recipes

            "Tuna Fried Rice",
            "Tuna Sandwich",
            "Tuna Omelette",
            "Luncheon Meat Fried Rice",
            "Luncheon Meat Sandwich",
            "Hotdog Sandwich",
            "Egg and Tomato Rice",
            "Egg and Cabbage Stir-Fry",
            "Garlic Egg Rice",
            "Sardines Fried Rice",
            "Sardines with Cabbage",
            "Eggplant Omelette",
            "Fried Eggplant",
            "Squash with Egg",
            "Ginisang Pechay",
            "Munggo Guisado",
            "Munggo with Dried Fish",
            "Pork Adobo",
            "Chicken with Ginger",
            "Chicken and Cabbage Stir-Fry",
            "Tocino Fried Rice",
            "Dried Fish and Rice",
            "Banana and Oatmeal",
            "Buttered Garlic Bread",
            "Calamansi Juice",
            "Ginisang Malunggay",
            "Ground Pork with Potato",
            "Tuna with Egg",
            "Sardines with Tomato",
            "Pork and Cabbage Stir-Fry",
            "Chicken Fried Rice"

        };
        String[][] dishIngs = {
            {"egg"},
            {"egg"},
            {"egg"},
            {"egg", "onion"},
            {"egg", "tomato"},
            {"rice", "garlic"},
            {"hotdog", "rice", "egg"},
            {"hotdog"},
            {"sardines", "garlic", "onion", "tomato"},
            {"sardines", "egg"},
            {"corned beef", "onion", "potato"},
            {"corned beef", "egg"},
            {"noodles", "egg"},
            {"noodles", "hotdog", "cabbage"},
            {"bread", "egg"},
            {"bread", "cheese"},
            {"chicken", "soy sauce", "garlic", "onion"},
            {"chicken", "potato", "carrot", "onion"},
            {"cabbage", "carrot", "garlic"},
            {"potato"},
            {"potato", "egg"},
            // Additional recipes

            {"rice", "canned tuna", "garlic"},
            {"bread", "canned tuna", "mayonnaise"},
            {"egg", "canned tuna", "onion"},
            {"rice", "luncheon meat", "garlic"},
            {"bread", "luncheon meat"},
            {"bread", "hotdog", "ketchup"},
            {"rice", "egg", "tomato"},
            {"egg", "cabbage", "garlic"},
            {"rice", "egg", "garlic"},
            {"rice", "sardines", "garlic"},
            {"sardines", "cabbage", "onion"},
            {"egg", "eggplant"},
            {"eggplant", "salt"},
            {"squash", "egg", "garlic"},
            {"pechay", "garlic", "onion"},
            {"mung beans", "garlic", "onion"},
            {"mung beans", "dried fish", "garlic"},
            {"pork", "soy sauce", "vinegar", "garlic"},
            {"chicken", "ginger", "onion"},
            {"chicken", "cabbage", "garlic"},
            {"rice", "tocino", "garlic"},
            {"dried fish", "rice"},
            {"banana", "oats", "milk"},
            {"bread", "butter", "garlic"},
            {"calamansi", "sugar"},
            {"malunggay", "garlic", "onion"},
            {"ground pork", "potato", "onion"},
            {"canned tuna", "egg"},
            {"sardines", "tomato", "onion"},
            {"pork", "cabbage", "garlic"},
            {"rice", "chicken", "garlic"}

        };
        String[] dishSteps = {
            "Heat oil in a pan, crack the egg in, fry until the white is set.",
            "Boil the egg in water for about 10 minutes, then peel.",
            "Beat the egg with a pinch of salt, pour into a hot oiled pan and stir until set.",
            "Saute chopped onion, pour in beaten egg, cook both sides.",
            "Saute chopped tomato, pour in beaten egg, cook both sides.",
            "Saute minced garlic in oil, add rice, stir-fry until hot and lightly browned.",
            "Fry sliced hotdog, add rice, push aside and scramble the egg, then mix together.",
            "Slice the hotdog and fry in oil until browned.",
            "Saute garlic, onion and tomato, add sardines, simmer for a few minutes.",
            "Saute sardines, pour in beaten egg and cook until set.",
            "Saute onion, add diced potato until soft, then add corned beef and mix.",
            "Mix corned beef into beaten egg, fry like an omelette.",
            "Cook noodles per the pack, stir in the egg while it simmers.",
            "Fry sliced hotdog, add cabbage, then the cooked noodles; mix well.",
            "Fry the egg and place it between two slices of bread.",
            "Place cheese between bread slices and toast in a pan until melted.",
            "Saute garlic and onion, add chicken, pour soy sauce and a little water, simmer until tender.",
            "Boil chicken with onion, add potato and carrot, simmer until soft, season with salt.",
            "Saute garlic, add carrot then cabbage, stir-fry until just tender.",
            "Slice potato thinly and fry in oil until golden.",
            "Fry diced potato until soft, pour in beaten egg and cook both sides.",
            // Additional recipes

            "Saute garlic, add canned tuna and cooked rice, then stir-fry until hot.",
            "Mix canned tuna with mayonnaise, spread on bread, and serve.",
            "Mix canned tuna with beaten egg and chopped onion, then fry until cooked.",
            "Fry sliced luncheon meat, add garlic and rice, then stir-fry.",
            "Fry luncheon meat and place it between slices of bread.",
            "Fry the hotdog, place it in bread, and add ketchup.",
            "Saute tomato, add beaten egg, then serve with rice.",
            "Saute garlic, add cabbage, then stir in beaten egg until cooked.",
            "Saute garlic, add cooked rice and egg, then stir-fry until hot.",
            "Saute garlic, add sardines and cooked rice, then mix well.",
            "Saute onion, add sardines and cabbage, then simmer until tender.",
            "Slice eggplant, dip in beaten egg, and fry until cooked.",
            "Slice eggplant, season with salt, and fry until tender.",
            "Saute garlic, add diced squash and a little water, then add egg and cook.",
            "Saute garlic and onion, add pechay, and cook until tender.",
            "Boil mung beans until soft, then saute garlic and onion and add the beans.",
            "Cook mung beans until soft, saute garlic, add dried fish and mung beans.",
            "Saute garlic, add pork, soy sauce and vinegar, then simmer until tender.",
            "Saute ginger and onion, add chicken and water, then simmer until cooked.",
            "Saute garlic, add chicken and cabbage, then cook until tender.",
            "Fry tocino until cooked, add garlic and rice, then stir-fry.",
            "Fry dried fish until cooked and serve with rice.",
            "Cook oats with milk, then add sliced banana.",
            "Mix minced garlic with butter, spread on bread, and toast in a pan.",
            "Mix calamansi juice with water and sugar, then stir until dissolved.",
            "Saute garlic and onion, add malunggay leaves, and cook until tender.",
            "Saute onion, add ground pork and diced potato, then cook thoroughly.",
            "Saute canned tuna, add beaten egg, and cook until the egg is set.",
            "Saute onion, add sardines and tomato, then simmer until soft.",
            "Saute garlic, add pork and cabbage, then stir-fry until cooked.",
            "Saute garlic, add chicken pieces and cooked rice, then stir-fry until hot."

        };

        // ---------- USER STATE ----------
        String[] myIngs = new String[20];
        int myCount = 0;
        double budget = 0;
        boolean needBudget = true;
        boolean running = true;

        // Menu Variables / Objects
        int menu = 0;
        boolean startmenu = true;
        boolean pass = true;
        boolean validation = true;
        String name = "";
        String password = "";

        // PROJECT DETAILS
        System.out.println();
        System.out.println("========================================");
        System.out.println("             PROJECT DETAILS            ");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Created By: Group 1");
        System.out.println();
        System.out.println("Contributors:");
        System.out.println("  > Gile");
        System.out.println("  > Jode");
        System.out.println("  > Jeorge");
        System.out.println("  > Magalacsan");
        System.out.println("  > Vargas");
        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println("                TOOLS USED              ");
        System.out.println("----------------------------------------");
        System.out.println();
        System.out.println("  > Java");
        System.out.println("  > Visual Studio Code");
        System.out.println("  > GitHub");
        System.out.println();
        System.out.println("========================================");
        System.out.println();

        System.out.println("========================================");
        System.out.println("          WELCOME TO OUR SYSTEM");
        System.out.println("========================================");
        System.out.println();
        System.out.println("                MAIN MENU               ");
        System.out.println();
        System.out.println("       [1] Create an Account");
        System.out.println();
        System.out.println("========================================");

        while (startmenu) {

            System.out.print("Enter Your Choice: ");

            if (sc.hasNextInt()) {
                menu = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("\nInvalid Input! Please Enter A Digit.");
                sc.next();
                continue;
            }

            if (menu == 1) {

                System.out.println();
                System.out.println("========================================");
                System.out.println("             CREATE ACCOUNT             ");
                System.out.println("========================================");
                System.out.println();

                System.out.print("Enter Your Desired Username: ");
                name = sc.nextLine();

                while (pass) {

                    System.out.print("Enter Your Desired Password: ");
                    password = sc.nextLine();

                    if (password.length() > 5 && password.length() <= 8) {
                        System.out.println();
                        pass = false;
                    } else {
                        System.out.println();
                        System.out.println("Password Must Be 6-8 Characters Only.");
                        System.out.println("Please Try Again.");
                        System.out.println();
                    }
                }

                System.out.println();
                System.out.println("----------------------------------------");
                System.out.println("       ACCOUNT CREATED SUCCESSFULLY!    ");
                System.out.println("----------------------------------------");
                System.out.println();
                System.out.println("Please Login ");

                System.out.println();
                System.out.println("========================================");
                System.out.println("                  LOGIN                 ");
                System.out.println("========================================");

                while (validation) {

                    System.out.println();
                    System.out.print("Enter Your Account Name: ");
                    String usern = sc.nextLine();

                    if (usern.equalsIgnoreCase(name)) {
                        System.out.println();
                        System.out.println("Account Name Verified!");
                        break;
                    } else {
                        System.out.println();
                        System.out.println("Incorrect Username. Please Try Again.");
                    }
                }

                do {

                    System.out.print("Enter Your Password: ");
                    String passw = sc.nextLine();

                    if (passw.equals(password)) {
                        System.out.println();
                        System.out.println("----------------------------------------");
                        System.out.println("          LOGIN SUCCESSFUL!             ");
                        System.out.println("----------------------------------------");
                        System.out.println();
                        System.out.println("You May Now Proceed!");
                        System.out.println();
                        System.out.println("Welcome! " + name);
                        System.out.println();
                        break;
                    } else {
                        System.out.println();
                        System.out.println("Incorrect Password. Please Try Again.");
                        System.out.println();
                    }

                } while (true);

                break;

            } else {

                System.out.println();
                System.out.println("Invalid Choice! Please Select 1");
                System.out.println();
            }

        }

        System.out.println("=====================================");
        System.out.println("      MEAL SUGGESTION SYSTEM");
        System.out.println("=====================================");

        while (running) {

            // ---------- STEP 1: BUDGET ----------
            if (needBudget) {
                budget = -1;
                while (budget <= 0) {
                    System.out.print("\nHow much is your budget? (P): ");
                    if (sc.hasNextDouble()) {
                        budget = sc.nextDouble();
                        if (budget <= 0) {
                            System.out.println("Budget must be more than 0.");
                        }
                    } else {
                        sc.next();
                        System.out.println("Please type a number, like 100.");
                    }
                }
                sc.nextLine(); // clear leftover newline
                needBudget = false;
            }

            // ---------- STEP 2: ENTER INGREDIENTS ----------
            System.out.println("\nType an ingredient and press Enter. Commands:");
            System.out.println("  list            - show available ingredients");
            System.out.println("  clear previous  - remove the last ingredient you typed");
            System.out.println("  clear all       - remove all typed ingredients");
            System.out.println("  done            - show dishes");

            boolean entering = true;
            while (entering) {
                System.out.print("\nIngredients that are common > ");
                String input = sc.nextLine().trim().toLowerCase();

                if (input.equals("done")) {
                    if (myCount == 0) {
                        System.out.println("Add at least one ingredient first.");
                    } else {
                        entering = false;
                    }
                } else if (input.equals("clear all")) {
                    myCount = 0;
                    System.out.println("Cleared all ingredients.");
                } else if (input.equals("clear previous") || input.equals("clear prev")) {
                    if (myCount > 0) {
                        myCount--;
                        System.out.println("Removed: " + myIngs[myCount]);
                    } else {
                        System.out.println("Nothing to remove.");
                    }
                } else if (input.equals("list")) {
                    System.out.println("Available ingredients:");
                    for (int i = 0; i < ingNames.length; i++) {
                        System.out.printf("  - %s (P%.2f)%n", ingNames[i], ingPrices[i]);
                    }
                } else if (input.equals("")) {
                    System.out.println("please enter an ingredients");
                } else {
                    int found = -1;
                    for (int i = 0; i < ingNames.length; i++) {
                        if (ingNames[i].equals(input)) {
                            found = i;
                        }
                    }
                    if (found == -1) {
                        System.out.println("\"" + input + "\" is not in my list. Type 'list' to see what I know.");
                    } else {
                        boolean duplicate = false;
                        for (int j = 0; j < myCount; j++) {
                            if (myIngs[j].equals(input)) {
                                duplicate = true;
                            }
                        }
                        if (duplicate) {
                            System.out.println("You already added " + input + ".");
                        } else if (myCount >= myIngs.length) {
                            System.out.println("Ingredient list is full.");
                        } else {
                            myIngs[myCount] = input;
                            myCount++;
                            System.out.println("Added: " + input);
                        }
                    }
                }

                if (entering) {
                    System.out.print("Your ingredients: ");
                    if (myCount == 0) {
                        System.out.print("(none)");
                    }
                    for (int i = 0; i < myCount; i++) {
                        System.out.print(myIngs[i]);
                        if (i < myCount - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.println();
                }
            }
            //MATCH AND RANK DISHES  
            int totalDishes = dishNames.length;
            int[] order = new int[totalDishes];
            int[] score = new int[totalDishes];
            int[] missingCount = new int[totalDishes];
            double[] dishCost = new double[totalDishes];
            int resultCount = 0;

            for (int d = 0; d < totalDishes; d++) {
                int matched = 0;
                double cost = 0;
                for (int k = 0; k < dishIngs[d].length; k++) {
                    String ing = dishIngs[d][k];
                    for (int m = 0; m < myCount; m++) {
                        if (myIngs[m].equals(ing)) {
                            matched++;
                        }
                    }
                    for (int p = 0; p < ingNames.length; p++) {
                        if (ingNames[p].equals(ing)) {
                            cost = cost + ingPrices[p];
                        }
                    }
                }
                int missing = dishIngs[d].length - matched;
                dishCost[d] = cost;
                missingCount[d] = missing;

                if (matched > 0) {
                    // lower score = better: affordable first, then fewest missing, then most matched
                    int overBudgetPenalty = 0;
                    if (cost > budget) {
                        overBudgetPenalty = 1000;
                    }
                    score[d] = overBudgetPenalty + (missing * 10) - matched;
                    order[resultCount] = d;
                    resultCount++;
                }
            }

            // insertion sort by score (keeps original order for ties)
            for (int i = 1; i < resultCount; i++) {
                int key = order[i];
                int j = i - 1;
                while (j >= 0 && score[order[j]] > score[key]) {
                    order[j + 1] = order[j];
                    j--;
                }
                order[j + 1] = key;
            }

            if (resultCount == 0) {
                System.out.println("\nNo dishes match. Try adding more ingredients.");
            }

            // ---------- STEP 4: SHOW RESULTS (5 at a time) ----------
            int start = 0;
            boolean showPage = true;
            boolean viewing = resultCount > 0;

            while (viewing) {
                int end = start + 5;
                if (end > resultCount) {
                    end = resultCount;
                }

                if (showPage) {
                    System.out.println("\n=====================================");
                    System.out.println("Dishes " + (start + 1) + "-" + end + " of " + resultCount + "  |  Budget: P" + budget);
                    System.out.println("=====================================");

                    for (int i = start; i < end; i++) {
                        int d = order[i];
                        System.out.println("\n" + (i + 1) + ". " + dishNames[d]);

                        if (missingCount[d] == 0) {
                            System.out.println("   You have everything for this!");
                        } else {
                            System.out.print("   Missing: ");
                            boolean first = true;
                            for (int k = 0; k < dishIngs[d].length; k++) {
                                boolean have = false;
                                for (int m = 0; m < myCount; m++) {
                                    if (myIngs[m].equals(dishIngs[d][k])) {
                                        have = true;
                                    }
                                }
                                if (!have) {
                                    if (!first) {
                                        System.out.print(", ");
                                    }
                                    System.out.print(dishIngs[d][k]);
                                    first = false;
                                }
                            }
                            System.out.println();
                        }

                        System.out.println("   Ingredients:");
                        for (int k = 0; k < dishIngs[d].length; k++) {
                            double price = 0;
                            for (int p = 0; p < ingNames.length; p++) {
                                if (ingNames[p].equals(dishIngs[d][k])) {
                                    price = ingPrices[p];
                                }
                            }
                            boolean have = false;
                            for (int m = 0; m < myCount; m++) {
                                if (myIngs[m].equals(dishIngs[d][k])) {
                                    have = true;
                                }
                            }
                            String tag = "";
                            if (have) {
                                tag = "  (you have this)";
                            }
                            System.out.println("     - " + dishIngs[d][k] + "  P" + price + tag);
                        }

                        System.out.println("   Total cost: P" + dishCost[d]);
                        double left = budget - dishCost[d];
                        if (left >= 0) {
                            System.out.println("   Budget left: P" + left);
                        } else {
                            System.out.println("   OVER BUDGET by P" + (-left));
                        }
                        System.out.println("   How to: " + dishSteps[d]);
                    }
                    showPage = false;
                }

                boolean moreAvailable = end < resultCount;
                System.out.println("\n-------------------------------------");
                if (moreAvailable) {
                    System.out.println("[M] View more dishes");
                }
                System.out.println("[A] Add / clear ingredients");
                System.out.println("[B] Change budget");
                System.out.println("[X] Exit");
                System.out.print("Choice: ");
                String choice = sc.nextLine().trim().toLowerCase();

                if (choice.equals("m")) {
                    if (moreAvailable) {
                        start = end;
                        showPage = true;
                    } else {
                        System.out.println("No more dishes to show.");
                    }
                } else if (choice.equals("a")) {
                    viewing = false;
                } else if (choice.equals("b")) {
                    needBudget = true;
                    viewing = false;
                } else if (choice.equals("x")) {
                    running = false;
                    viewing = false;
                } else {
                    System.out.println("Invalid choice.");
                }
            }

            // if there were no results, loop back to ingredient entry (list is kept so they can clear it)
        }

        System.out.println("\nThanks for using the Meal Suggestion System. Eat well!");
        sc.close();
    }
}
