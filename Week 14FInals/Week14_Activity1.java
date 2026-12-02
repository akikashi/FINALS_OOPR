import java.util.Scanner;

/**
 * WEEK 14 - F_ACTIVITY 1 - Java Array
 * All 10 programs combined in ONE file, selected from a menu.
 * Rules followed: arrays, loops, conditionals and methods only.
 * No ArrayList, collections, streams, database or built-in sorting.
 */
public class Week14_Activity1 {

    static final Scanner sc = new Scanner(System.in);

    // ------------------------------------------------------------------
    // MAIN MENU
    // ------------------------------------------------------------------
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n==========================================");
            System.out.println("   WEEK 14 - F_ACTIVITY 1: JAVA ARRAYS");
            System.out.println("==========================================");
            System.out.println(" 1. Exam Score Statistics");
            System.out.println(" 2. Store Stock Reorder Report");
            System.out.println(" 3. Branch Sales Matrix");
            System.out.println(" 4. Classroom Seat Booking");
            System.out.println(" 5. Temperature Monitoring");
            System.out.println(" 6. Shopping Cart and Checkout");
            System.out.println(" 7. Warehouse Stock Transfers");
            System.out.println(" 8. Student Performance Analyzer");
            System.out.println(" 9. Consecutive Theater Reservations");
            System.out.println("10. Weekly Inventory and Lost Sales");
            System.out.println(" 0. Exit");
            int choice = readInt("Select a program (0-10): ", 0, 10);
            System.out.println();

            switch (choice) {
                case 1: program1(); break;
                case 2: program2(); break;
                case 3: program3(); break;
                case 4: program4(); break;
                case 5: program5(); break;
                case 6: program6(); break;
                case 7: program7(); break;
                case 8: program8(); break;
                case 9: program9(); break;
                case 10: program10(); break;
                case 0:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }

    // ------------------------------------------------------------------
    // SHARED INPUT HELPER: validates the range and reprompts when invalid
    // ------------------------------------------------------------------
    static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Invalid input. Enter a value from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number from " + min + " to " + max + ".");
            }
        }
    }

    // ==================================================================
    // PROGRAM 1: Exam Score Statistics (1D)
    // ==================================================================
    static void program1() {
        System.out.println("--- Program 1: Exam Score Statistics ---");
        int n = readInt("Number of students (1-50): ", 1, 50);
        int[] scores = new int[n];

        for (int i = 0; i < n; i++) {
            scores[i] = readInt("Score of student " + (i + 1) + " (0-100): ", 0, 100);
        }

        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int pass = 0;
        int fail = 0;

        for (int i = 0; i < n; i++) {
            sum += scores[i];
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
            if (scores[i] >= 75) {
                pass++;
            } else {
                fail++;
            }
        }

        double average = (double) sum / n;
        System.out.println("\nAverage score : " + String.format("%.2f", average));
        System.out.println("Highest score : " + highest);
        System.out.println("Lowest score  : " + lowest);
        System.out.println("Passing (>=75): " + pass);
        System.out.println("Failing (<75) : " + fail);

        System.out.print("Student number(s) with the highest score: ");
        boolean first = true;
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(i + 1);
                first = false;
            }
        }
        System.out.println();
    }

    // ==================================================================
    // PROGRAM 2: Store Stock Reorder Report (1D, parallel arrays)
    // ==================================================================
    static void program2() {
        System.out.println("--- Program 2: Store Stock Reorder Report ---");
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        int[] stock = new int[names.length];

        int totalStock = 0;
        for (int i = 0; i < names.length; i++) {
            stock[i] = readInt("Stock of " + names[i] + " (0-10000): ", 0, 10000);
            totalStock += stock[i];
        }

        int totalOrder = 0;
        System.out.println();
        System.out.printf("%-10s %6s %8s %7s %-9s %9s%n",
                "Product", "Stock", "Reorder", "Target", "Status", "SuggOrder");
        for (int i = 0; i < names.length; i++) {
            boolean flagged = stock[i] <= reorder[i];
            int suggested = 0;
            if (flagged) {
                suggested = target[i] - stock[i];
                totalOrder += suggested;
            }
            System.out.printf("%-10s %6d %8d %7d %-9s %9d%n",
                    names[i], stock[i], reorder[i], target[i],
                    flagged ? "REORDER" : "OK", suggested);
        }
        System.out.println("\nTotal units in stock    : " + totalStock);
        System.out.println("Total suggested order   : " + totalOrder);
    }

    // ==================================================================
    // PROGRAM 3: Branch Sales Matrix (2D)
    // ==================================================================
    static void program3() {
        System.out.println("--- Program 3: Branch Sales Matrix ---");
        int branches = 3;
        int days = 5;
        int[][] sales = new int[branches][days];

        for (int r = 0; r < branches; r++) {
            for (int c = 0; c < days; c++) {
                sales[r][c] = readInt("Sales for Branch " + (r + 1) + ", Day " + (c + 1)
                        + " (0-1000000): ", 0, 1000000);
            }
        }

        int[] branchTotal = new int[branches];
        int[] dayTotal = new int[days];
        int grandTotal = 0;

        for (int r = 0; r < branches; r++) {
            for (int c = 0; c < days; c++) {
                branchTotal[r] += sales[r][c];
                dayTotal[c] += sales[r][c];
                grandTotal += sales[r][c];
            }
        }

        System.out.println("\nSales matrix (PHP):");
        System.out.printf("%-10s", "");
        for (int c = 0; c < days; c++) {
            System.out.printf("%10s", "Day " + (c + 1));
        }
        System.out.printf("%12s%n", "Total");
        for (int r = 0; r < branches; r++) {
            System.out.printf("%-10s", "Branch " + (r + 1));
            for (int c = 0; c < days; c++) {
                System.out.printf("%10d", sales[r][c]);
            }
            System.out.printf("%12d%n", branchTotal[r]);
        }
        System.out.printf("%-10s", "Day total");
        for (int c = 0; c < days; c++) {
            System.out.printf("%10d", dayTotal[c]);
        }
        System.out.printf("%12d%n", grandTotal);

        int highest = branchTotal[0];
        for (int r = 1; r < branches; r++) {
            if (branchTotal[r] > highest) {
                highest = branchTotal[r];
            }
        }
        System.out.println("\nGrand total: PHP " + grandTotal);
        System.out.print("Highest branch total (PHP " + highest + "): ");
        boolean first = true;
        for (int r = 0; r < branches; r++) {
            if (branchTotal[r] == highest) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Branch " + (r + 1));
                first = false;
            }
        }
        System.out.println();
    }

    // ==================================================================
    // PROGRAM 4: Classroom Seat Booking (2D + menu)
    // ==================================================================
    static void program4() {
        System.out.println("--- Program 4: Classroom Seat Booking ---");
        int[][] seats = new int[4][5]; // 0 = available, 1 = booked
        displaySeats(seats);

        boolean running = true;
        while (running) {
            System.out.println("\n1. Book a seat");
            System.out.println("2. Cancel a seat");
            System.out.println("3. Display seats");
            System.out.println("4. Exit");
            int op = readInt("Choose (1-4): ", 1, 4);

            if (op == 1) {
                int row = readInt("Row (1-4): ", 1, 4) - 1;
                int col = readInt("Column (1-5): ", 1, 5) - 1;
                if (seats[row][col] == 1) {
                    System.out.println("Rejected: that seat is already booked.");
                } else {
                    seats[row][col] = 1;
                    System.out.println("Seat booked.");
                }
                System.out.println("Available seats: " + countAvailable(seats));
            } else if (op == 2) {
                int row = readInt("Row (1-4): ", 1, 4) - 1;
                int col = readInt("Column (1-5): ", 1, 5) - 1;
                if (seats[row][col] == 0) {
                    System.out.println("Rejected: that seat is already empty.");
                } else {
                    seats[row][col] = 0;
                    System.out.println("Booking cancelled.");
                }
                System.out.println("Available seats: " + countAvailable(seats));
            } else if (op == 3) {
                displaySeats(seats);
            } else {
                running = false;
                System.out.println("Leaving seat booking.");
            }
        }
    }

    static int countAvailable(int[][] seats) {
        int count = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    static void displaySeats(int[][] seats) {
        System.out.println("\nSeat matrix (0 = available, 1 = booked):");
        System.out.print("       ");
        for (int c = 0; c < seats[0].length; c++) {
            System.out.print("C" + (c + 1) + " ");
        }
        System.out.println();
        for (int r = 0; r < seats.length; r++) {
            System.out.print("Row " + (r + 1) + "  ");
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(seats[r][c] + "  ");
            }
            System.out.println();
        }
        System.out.println("Available seats: " + countAvailable(seats));
    }

    // ==================================================================
    // PROGRAM 5: Temperature Monitoring (2D)
    // ==================================================================
    static void program5() {
        System.out.println("--- Program 5: Temperature Monitoring ---");
        int sensors = 3;
        int periods = 4;
        int[][] temp = new int[sensors][periods];

        for (int r = 0; r < sensors; r++) {
            for (int c = 0; c < periods; c++) {
                temp[r][c] = readInt("Sensor " + (r + 1) + ", Period " + (c + 1)
                        + " (-20 to 60 C): ", -20, 60);
            }
        }

        System.out.println("\nAverage temperature per sensor:");
        for (int r = 0; r < sensors; r++) {
            int sum = 0;
            for (int c = 0; c < periods; c++) {
                sum += temp[r][c];
            }
            System.out.printf("Sensor %d: %.2f C%n", r + 1, (double) sum / periods);
        }

        System.out.println("\nAlerts (reading greater than 35 C):");
        int alerts = 0;
        for (int r = 0; r < sensors; r++) {
            for (int c = 0; c < periods; c++) {
                if (temp[r][c] > 35) {
                    System.out.println("ALERT: Sensor " + (r + 1) + ", Period " + (c + 1)
                            + " = " + temp[r][c] + " C");
                    alerts++;
                }
            }
        }
        if (alerts == 0) {
            System.out.println("No alerts.");
        }

        int max = temp[0][0];
        for (int r = 0; r < sensors; r++) {
            for (int c = 0; c < periods; c++) {
                if (temp[r][c] > max) {
                    max = temp[r][c];
                }
            }
        }
        System.out.println("\nMaximum temperature: " + max + " C at:");
        for (int r = 0; r < sensors; r++) {
            for (int c = 0; c < periods; c++) {
                if (temp[r][c] == max) {
                    System.out.println("  Sensor " + (r + 1) + ", Period " + (c + 1));
                }
            }
        }
    }

    // ==================================================================
    // PROGRAM 6: Shopping Cart and Checkout (1D parallel arrays)
    // ==================================================================
    static void program6() {
        System.out.println("--- Program 6: Shopping Cart and Checkout ---");
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[names.length];

        boolean saleOver = false;
        while (!saleOver) {
            System.out.println("\n1. Add item");
            System.out.println("2. Remove quantity");
            System.out.println("3. View cart");
            System.out.println("4. Pay");
            System.out.println("5. Cancel sale");
            int op = readInt("Choose (1-5): ", 1, 5);

            if (op == 1) {
                showProducts(names, prices, stock);
                int p = readInt("Product number (1-" + names.length + "): ", 1, names.length) - 1;
                int q = readInt("Quantity to add (1-10000): ", 1, 10000);
                if (cart[p] + q > stock[p]) {
                    System.out.println("Rejected: only " + (stock[p] - cart[p])
                            + " more " + names[p] + " available.");
                } else {
                    cart[p] += q;
                    System.out.println("Added. Cart now has " + cart[p] + " x " + names[p] + ".");
                }
            } else if (op == 2) {
                if (cartItemCount(cart) == 0) {
                    System.out.println("Rejected: the cart is empty.");
                } else {
                    int p = readInt("Product number (1-" + names.length + "): ", 1, names.length) - 1;
                    int q = readInt("Quantity to remove (1-10000): ", 1, 10000);
                    if (q > cart[p]) {
                        System.out.println("Rejected: cart only has " + cart[p] + " x " + names[p] + ".");
                    } else {
                        cart[p] -= q;
                        System.out.println("Removed. Cart now has " + cart[p] + " x " + names[p] + ".");
                    }
                }
            } else if (op == 3) {
                viewCart(names, prices, cart);
            } else if (op == 4) {
                if (cartItemCount(cart) == 0) {
                    System.out.println("Rejected: cannot check out an empty cart.");
                    continue;
                }

                int subtotal = cartSubtotal(prices, cart);
                long subtotalCentavos = subtotal * 100L;
                long discountCentavos = 0;
                if (subtotal >= 1000) {
                    // 10 percent of the subtotal, rounded half up to a centavo
                    discountCentavos = (subtotalCentavos * 10 + 50) / 100;
                }
                long totalCentavos = subtotalCentavos - discountCentavos;

                viewCart(names, prices, cart);
                System.out.println("Discount : " + money(discountCentavos));
                System.out.println("TOTAL    : " + money(totalCentavos));

                int cash = readInt("Cash payment in whole pesos (0-10000000): ", 0, 10000000);
                long cashCentavos = cash * 100L;
                if (cashCentavos < totalCentavos) {
                    System.out.println("Rejected: insufficient payment. Cart and stock unchanged.");
                    continue;
                }

                // Payment successful: deduct stock only now
                for (int i = 0; i < names.length; i++) {
                    stock[i] -= cart[i];
                }

                System.out.println("\n========== RECEIPT ==========");
                for (int i = 0; i < names.length; i++) {
                    if (cart[i] > 0) {
                        System.out.printf("%-10s %3d x %4d = %s%n", names[i], cart[i], prices[i],
                                money(cart[i] * prices[i] * 100L));
                    }
                }
                System.out.println("Subtotal : " + money(subtotalCentavos));
                System.out.println("Discount : " + money(discountCentavos));
                System.out.println("Total    : " + money(totalCentavos));
                System.out.println("Cash     : " + money(cashCentavos));
                System.out.println("Change   : " + money(cashCentavos - totalCentavos));
                System.out.println("=============================");
                System.out.println("Sale complete.");
                saleOver = true;
            } else {
                System.out.println("Sale cancelled. Stock unchanged.");
                saleOver = true;
            }
        }
    }

    static void showProducts(String[] names, int[] prices, int[] stock) {
        System.out.println("Products:");
        for (int i = 0; i < names.length; i++) {
            System.out.printf("  %d. %-10s PHP %4d  (stock %d)%n", i + 1, names[i], prices[i], stock[i]);
        }
    }

    static int cartItemCount(int[] cart) {
        int total = 0;
        for (int i = 0; i < cart.length; i++) {
            total += cart[i];
        }
        return total;
    }

    static int cartSubtotal(int[] prices, int[] cart) {
        int total = 0;
        for (int i = 0; i < cart.length; i++) {
            total += prices[i] * cart[i];
        }
        return total;
    }

    static void viewCart(String[] names, int[] prices, int[] cart) {
        System.out.println("\nCart:");
        if (cartItemCount(cart) == 0) {
            System.out.println("  (empty)");
        } else {
            for (int i = 0; i < names.length; i++) {
                if (cart[i] > 0) {
                    System.out.printf("  %-10s %3d x %4d = %6d%n", names[i], cart[i], prices[i],
                            cart[i] * prices[i]);
                }
            }
        }
        System.out.println("Subtotal : PHP " + cartSubtotal(prices, cart) + ".00");
    }

    static String money(long centavos) {
        return String.format("PHP %,d.%02d", centavos / 100, centavos % 100);
    }

    // ==================================================================
    // PROGRAM 7: Warehouse Stock Transfers (1D + 2D)
    // ==================================================================
    static void program7() {
        System.out.println("--- Program 7: Warehouse Stock Transfers ---");
        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4]; // source, destination, product, quantity
        int historyCount = 0;

        displayStock(stock);

        boolean running = true;
        while (running) {
            System.out.println("\n1. Transfer stock");
            System.out.println("2. Display stock");
            System.out.println("3. Show history");
            System.out.println("4. Exit");
            int op = readInt("Choose (1-4): ", 1, 4);

            if (op == 1) {
                int src = readInt("Source warehouse (1-3): ", 1, 3) - 1;
                int dst = readInt("Destination warehouse (1-3): ", 1, 3) - 1;
                int prod = readInt("Product (1-4): ", 1, 4) - 1;
                int qty = readInt("Quantity (1-1000): ", 1, 1000);

                String error = null;
                if (src == dst) {
                    error = "source and destination must be different warehouses.";
                } else if (historyCount >= history.length) {
                    error = "history is full (50 transfers).";
                } else if (stock[src][prod] < qty) {
                    error = "source warehouse only has " + stock[src][prod] + " units.";
                } else if (stock[dst][prod] + qty > 1000) {
                    error = "destination capacity of 1000 would be exceeded.";
                }

                if (error != null) {
                    System.out.println("Transfer rejected: " + error + " Nothing changed.");
                } else {
                    int before = grandTotal(stock);
                    stock[src][prod] -= qty;
                    stock[dst][prod] += qty;
                    history[historyCount][0] = src + 1;
                    history[historyCount][1] = dst + 1;
                    history[historyCount][2] = prod + 1;
                    history[historyCount][3] = qty;
                    historyCount++;
                    int after = grandTotal(stock);

                    System.out.println("Transfer recorded. Warehouse " + (src + 1) + " product "
                            + (prod + 1) + " = " + stock[src][prod] + ", Warehouse " + (dst + 1)
                            + " product " + (prod + 1) + " = " + stock[dst][prod] + ".");
                    if (before == after) {
                        System.out.println("Check passed: total stock unchanged at " + after + ".");
                    } else {
                        System.out.println("ERROR: total stock changed from " + before + " to " + after + "!");
                    }
                }
            } else if (op == 2) {
                displayStock(stock);
            } else if (op == 3) {
                System.out.println("\nTransfer history (" + historyCount + " of 50 used):");
                if (historyCount == 0) {
                    System.out.println("  (no transfers yet)");
                }
                for (int i = 0; i < historyCount; i++) {
                    System.out.printf("  #%d: Warehouse %d -> Warehouse %d, Product %d, Qty %d%n",
                            i + 1, history[i][0], history[i][1], history[i][2], history[i][3]);
                }
            } else {
                running = false;
                System.out.println("Leaving transfers.");
            }
        }
    }

    static int grandTotal(int[][] stock) {
        int total = 0;
        for (int r = 0; r < stock.length; r++) {
            for (int c = 0; c < stock[r].length; c++) {
                total += stock[r][c];
            }
        }
        return total;
    }

    static void displayStock(int[][] stock) {
        System.out.println("\nStock (rows = warehouses, columns = products):");
        System.out.printf("%-12s%8s%8s%8s%8s%n", "", "P1", "P2", "P3", "P4");
        for (int r = 0; r < stock.length; r++) {
            System.out.printf("%-12s", "Warehouse " + (r + 1));
            for (int c = 0; c < stock[r].length; c++) {
                System.out.printf("%8d", stock[r][c]);
            }
            System.out.println();
        }
        System.out.printf("%-12s", "Product total");
        for (int c = 0; c < stock[0].length; c++) {
            int sum = 0;
            for (int r = 0; r < stock.length; r++) {
                sum += stock[r][c];
            }
            System.out.printf("%8d", sum);
        }
        System.out.println();
        System.out.println("Combined total: " + grandTotal(stock));
    }

    // ==================================================================
    // PROGRAM 8: Student Performance Analyzer (1D + 2D)
    // ==================================================================
    static void program8() {
        System.out.println("--- Program 8: Student Performance Analyzer ---");
        int subjects = 4;
        int n = readInt("Number of students (2-10): ", 2, 10);
        int[][] marks = new int[n][subjects];

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < subjects; c++) {
                marks[r][c] = readInt("Student " + (r + 1) + ", Subject " + (c + 1)
                        + " (0-100): ", 0, 100);
            }
        }

        double[] average = new double[n];
        boolean[] qualified = new boolean[n];
        int[] subjectSum = new int[subjects];

        for (int r = 0; r < n; r++) {
            int sum = 0;
            boolean allAbove60 = true;
            for (int c = 0; c < subjects; c++) {
                sum += marks[r][c];
                subjectSum[c] += marks[r][c];
                if (marks[r][c] < 60) {
                    allAbove60 = false;
                }
            }
            average[r] = sum / (double) subjects;
            qualified[r] = average[r] >= 75 && allAbove60;
        }

        // Manual insertion sort on an INDEX array, descending by average.
        // The marks rows themselves are never moved.
        int[] order = new int[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        for (int i = 1; i < n; i++) {
            int key = order[i];
            int j = i - 1;
            while (j >= 0 && average[order[j]] < average[key]) {
                order[j + 1] = order[j];
                j--;
            }
            order[j + 1] = key;
        }

        // Competition ranking: 1, 1, 3 ...
        int[] rank = new int[n];
        rank[order[0]] = 1;
        for (int i = 1; i < n; i++) {
            if (average[order[i]] == average[order[i - 1]]) {
                rank[order[i]] = rank[order[i - 1]];
            } else {
                rank[order[i]] = i + 1;
            }
        }

        System.out.println("\nStudent results (input order):");
        System.out.printf("%-9s %-8s %-11s%n", "Student", "Average", "Status");
        for (int r = 0; r < n; r++) {
            System.out.printf("%-9d %-8.2f %-11s%n", r + 1, average[r],
                    qualified[r] ? "Qualified" : "Not Qualified");
        }

        System.out.println("\nRanking (highest average first):");
        System.out.printf("%-6s %-9s %-8s%n", "Rank", "Student", "Average");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-6d %-9d %-8.2f%n", rank[order[i]], order[i] + 1, average[order[i]]);
        }

        System.out.println("\nSubject averages:");
        int lowestSum = subjectSum[0];
        for (int c = 0; c < subjects; c++) {
            System.out.printf("Subject %d: %.2f%n", c + 1, subjectSum[c] / (double) n);
            if (subjectSum[c] < lowestSum) {
                lowestSum = subjectSum[c];
            }
        }
        // Ties are compared using the integer sums so there are no rounding problems.
        System.out.print("Subject(s) needing support (lowest average " + String.format("%.2f", lowestSum / (double) n) + "): ");
        boolean first = true;
        for (int c = 0; c < subjects; c++) {
            if (subjectSum[c] == lowestSum) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Subject " + (c + 1));
                first = false;
            }
        }
        System.out.println();
    }

    // ==================================================================
    // PROGRAM 9: Consecutive Theater Reservations (2D)
    // ==================================================================
    static void program9() {
        System.out.println("--- Program 9: Consecutive Theater Reservations ---");
        int rows = 5;
        int cols = 8;
        int[][] seats = new int[rows][cols]; // 0 = available, positive = booking ID
        int nextId = 1;

        boolean running = true;
        while (running) {
            System.out.println("\n1. Book a group");
            System.out.println("2. Cancel by booking ID");
            System.out.println("3. Display seats");
            System.out.println("4. Exit");
            int op = readInt("Choose (1-4): ", 1, 4);

            if (op == 1) {
                int size = readInt("Group size (1-8): ", 1, 8);
                int foundRow = -1;
                int foundCol = -1;

                // row-first, left-to-right search for the first contiguous free block
                for (int r = 0; r < rows && foundRow == -1; r++) {
                    for (int c = 0; c <= cols - size && foundRow == -1; c++) {
                        boolean free = true;
                        for (int k = 0; k < size; k++) {
                            if (seats[r][c + k] != 0) {
                                free = false;
                                break;
                            }
                        }
                        if (free) {
                            foundRow = r;
                            foundCol = c;
                        }
                    }
                }

                if (foundRow == -1) {
                    System.out.println("Rejected: no row has " + size
                            + " consecutive free seats. Nothing changed.");
                } else {
                    for (int k = 0; k < size; k++) {
                        seats[foundRow][foundCol + k] = nextId;
                    }
                    System.out.println("Booking ID " + nextId + ": Row " + (foundRow + 1)
                            + ", seats " + (foundCol + 1) + " to " + (foundCol + size) + ".");
                    nextId++;
                }
                System.out.println("Available seats: " + countFree(seats));
            } else if (op == 2) {
                int id = readInt("Booking ID to cancel: ", 1, Integer.MAX_VALUE);
                int freed = 0;
                for (int r = 0; r < rows; r++) {
                    for (int c = 0; c < cols; c++) {
                        if (seats[r][c] == id) {
                            seats[r][c] = 0;
                            freed++;
                        }
                    }
                }
                if (freed == 0) {
                    System.out.println("Rejected: booking ID " + id + " is unknown or already cancelled.");
                } else {
                    System.out.println("Booking " + id + " cancelled. " + freed + " seat(s) freed.");
                }
                System.out.println("Available seats: " + countFree(seats));
            } else if (op == 3) {
                System.out.println("\nTheater (. = available, number = booking ID):");
                System.out.print("      ");
                for (int c = 0; c < cols; c++) {
                    System.out.printf("%4d", c + 1);
                }
                System.out.println();
                for (int r = 0; r < rows; r++) {
                    System.out.print("Row " + (r + 1) + " ");
                    for (int c = 0; c < cols; c++) {
                        if (seats[r][c] == 0) {
                            System.out.printf("%4s", ".");
                        } else {
                            System.out.printf("%4d", seats[r][c]);
                        }
                    }
                    System.out.println();
                }
                System.out.println("Available seats: " + countFree(seats));
            } else {
                running = false;
                System.out.println("Leaving theater reservations.");
            }
        }
    }

    static int countFree(int[][] seats) {
        int count = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    // ==================================================================
    // PROGRAM 10: Weekly Inventory and Lost Sales (1D + 2D)
    // ==================================================================
    static void program10() {
        System.out.println("--- Program 10: Weekly Inventory and Lost Sales ---");
        int products = 3;
        int days = 7;
        int[] opening = {10, 15, 20};
        int[] stock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};

        int[][] received = new int[products][days];
        int[][] demand = new int[products][days];
        int[][] sold = new int[products][days];
        int[][] closing = new int[products][days];

        for (int d = 0; d < days; d++) {
            System.out.println("\n--- Day " + (d + 1) + " ---");
            for (int p = 0; p < products; p++) {
                received[p][d] = readInt("Product " + (p + 1) + " delivery (0-1000): ", 0, 1000);
                demand[p][d] = readInt("Product " + (p + 1) + " customer demand (0-1000): ", 0, 1000);

                int available = stock[p] + received[p][d]; // delivery is added BEFORE demand
                if (demand[p][d] < available) {
                    sold[p][d] = demand[p][d];
                } else {
                    sold[p][d] = available;
                }
                closing[p][d] = available - sold[p][d];
                stock[p] = closing[p][d]; // unmet demand is lost, never carried forward
            }
        }

        int[] unitsSold = new int[products];
        int[] lostUnits = new int[products];
        int[] delivered = new int[products];
        int[] revenue = new int[products];
        int[] dayRevenue = new int[days];

        for (int p = 0; p < products; p++) {
            for (int d = 0; d < days; d++) {
                unitsSold[p] += sold[p][d];
                lostUnits[p] += demand[p][d] - sold[p][d];
                delivered[p] += received[p][d];
                dayRevenue[d] += sold[p][d] * price[p];
            }
            revenue[p] = unitsSold[p] * price[p];
        }

        System.out.println("\n========== WEEKLY REPORT ==========");
        System.out.printf("%-10s %10s %10s %10s %10s%n", "Product", "Units sold", "Lost units",
                "Revenue", "Final stock");
        for (int p = 0; p < products; p++) {
            System.out.printf("%-10s %10d %10d %10d %10d%n", "Product " + (p + 1), unitsSold[p],
                    lostUnits[p], revenue[p], stock[p]);
        }

        System.out.println("\nRevenue per day (PHP):");
        for (int d = 0; d < days; d++) {
            System.out.println("  Day " + (d + 1) + ": " + dayRevenue[d]);
        }

        int highest = dayRevenue[0];
        for (int d = 1; d < days; d++) {
            if (dayRevenue[d] > highest) {
                highest = dayRevenue[d];
            }
        }
        System.out.print("Highest revenue day(s) (PHP " + highest + "): ");
        boolean first = true;
        for (int d = 0; d < days; d++) {
            if (dayRevenue[d] == highest) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Day " + (d + 1));
                first = false;
            }
        }
        System.out.println();

        System.out.println("\nLow-stock alerts (final stock at or below reorder level):");
        int alerts = 0;
        for (int p = 0; p < products; p++) {
            if (stock[p] <= reorder[p]) {
                System.out.println("  ALERT: Product " + (p + 1) + " has " + stock[p]
                        + " left (reorder level " + reorder[p] + ")");
                alerts++;
            }
        }
        if (alerts == 0) {
            System.out.println("  None.");
        }

        System.out.println("\nVerification (opening + deliveries - sales = closing):");
        for (int p = 0; p < products; p++) {
            int expected = opening[p] + delivered[p] - unitsSold[p];
            int actual = closing[p][days - 1];
            System.out.println("  Product " + (p + 1) + ": " + opening[p] + " + " + delivered[p] + " - "
                    + unitsSold[p] + " = " + expected + " vs closing " + actual + " -> "
                    + (expected == actual ? "OK" : "MISMATCH"));
        }
    }
}
