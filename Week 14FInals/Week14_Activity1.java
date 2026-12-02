import java.util.Scanner;

/**
 * WEEK 14 - F_ACTIVITY 1 - Java Array
 * All 10 programs combined in ONE file, selected from a menu.
 * Rules followed: arrays, loops, conditionals and methods only.
 * No ArrayList, collections, streams, database or built-in sorting.
 * Console output follows the "ALL OUTPUTS" reference sheet.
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
        int n = readInt("Students: ", 1, 50);
        int[] scores = new int[n];

        for (int i = 0; i < n; i++) {
            scores[i] = readInt("Score " + (i + 1) + ": ", 0, 100);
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
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Highest: " + highest + " Lowest: " + lowest);
        System.out.println("Passed: " + pass + " Failed: " + fail);

        System.out.print("Top student numbers: ");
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
            stock[i] = readInt(names[i] + " stock: ", 0, 10000);
            totalStock += stock[i];
        }

        int totalOrder = 0;
        for (int i = 0; i < names.length; i++) {
            if (stock[i] <= reorder[i]) { // at the reorder level counts as flagged
                int suggested = target[i] - stock[i];
                totalOrder += suggested;
                System.out.println(names[i] + " stock=" + stock[i] + " order=" + suggested);
            } else {
                System.out.println(names[i] + " stock=" + stock[i] + " OK (no reorder)");
            }
        }
        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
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
                sales[r][c] = readInt("Branch " + (r + 1) + " day " + (c + 1) + ": ", 0, 1000000);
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

        for (int r = 0; r < branches; r++) {
            System.out.println("Branch " + (r + 1) + " PHP " + branchTotal[r]);
        }
        for (int c = 0; c < days; c++) {
            System.out.println("Day " + (c + 1) + " PHP " + dayTotal[c]);
        }
        System.out.println("Grand total PHP " + grandTotal);

        int highest = branchTotal[0];
        for (int r = 1; r < branches; r++) {
            if (branchTotal[r] > highest) {
                highest = branchTotal[r];
            }
        }
        System.out.print("Top branch: ");
        boolean first = true;
        for (int r = 0; r < branches; r++) {
            if (branchTotal[r] == highest) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(r + 1);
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
        printSeats(seats);

        boolean running = true;
        while (running) {
            System.out.println("1 Book  2 Cancel  3 Display  0 Exit");
            int op = readInt("Choice: ", 0, 3);

            if (op == 1) {
                int row = readInt("Row: ", 1, 4) - 1;
                int col = readInt("Column: ", 1, 5) - 1;
                if (seats[row][col] == 1) {
                    System.out.println("Seat already booked. Nothing changed.");
                } else {
                    seats[row][col] = 1;
                }
                printSeats(seats);
            } else if (op == 2) {
                int row = readInt("Row: ", 1, 4) - 1;
                int col = readInt("Column: ", 1, 5) - 1;
                if (seats[row][col] == 0) {
                    System.out.println("Seat is already empty. Nothing changed.");
                } else {
                    seats[row][col] = 0;
                }
                printSeats(seats);
            } else if (op == 3) {
                printSeats(seats);
            } else {
                running = false;
            }
        }
    }

    static void printSeats(int[][] seats) {
        int available = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(seats[r][c]);
                if (c < seats[r].length - 1) {
                    System.out.print(" ");
                }
                if (seats[r][c] == 0) {
                    available++;
                }
            }
            System.out.println();
        }
        System.out.println("Available: " + available);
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
            int sum = 0;
            for (int c = 0; c < periods; c++) {
                temp[r][c] = readInt("Sensor " + (r + 1) + " period " + (c + 1) + ": ", -20, 60);
                sum += temp[r][c];
            }
            System.out.printf("Sensor %d average: %.2f%n", r + 1, (double) sum / periods);
        }

        int max = temp[0][0];
        for (int r = 0; r < sensors; r++) {
            for (int c = 0; c < periods; c++) {
                if (temp[r][c] > max) {
                    max = temp[r][c];
                }
            }
        }
        System.out.println("Maximum temperature: " + max);

        int alerts = 0;
        for (int r = 0; r < sensors; r++) {
            for (int c = 0; c < periods; c++) {
                if (temp[r][c] > 35) {
                    System.out.println("ALERT sensor " + (r + 1) + " period " + (c + 1)
                            + " temperature " + temp[r][c]);
                    alerts++;
                }
            }
        }
        if (alerts == 0) {
            System.out.println("No alerts (nothing above 35)");
        }

        for (int r = 0; r < sensors; r++) {
            for (int c = 0; c < periods; c++) {
                if (temp[r][c] == max) {
                    System.out.println("Maximum at sensor " + (r + 1) + " period " + (c + 1));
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
            for (int i = 0; i < names.length; i++) {
                System.out.println((i + 1) + " " + names[i] + " PHP " + prices[i]
                        + " stock=" + stock[i] + " cart=" + cart[i]);
            }
            System.out.println("1 Add  2 Remove  3 View  4 Pay  0 Cancel");
            int op = readInt("Choice: ", 0, 4);

            if (op == 1) {
                int p = readInt("Product number: ", 1, names.length) - 1;
                int q = readInt("Quantity: ", 1, 10000);
                if (cart[p] + q > stock[p]) {
                    System.out.println("Rejected: only " + (stock[p] - cart[p])
                            + " more " + names[p] + " available.");
                } else {
                    cart[p] += q; // repeated additions are combined
                }
            } else if (op == 2) {
                int p = readInt("Product number: ", 1, names.length) - 1;
                int q = readInt("Quantity: ", 1, 10000);
                if (q > cart[p]) {
                    System.out.println("Rejected: cart only has " + cart[p] + " x " + names[p] + ".");
                } else {
                    cart[p] -= q;
                }
            } else if (op == 3) {
                if (cartItemCount(cart) == 0) {
                    System.out.println("Cart is empty.");
                }
                for (int i = 0; i < names.length; i++) {
                    if (cart[i] > 0) {
                        System.out.println(names[i] + " x " + cart[i] + " = PHP " + (cart[i] * prices[i]));
                    }
                }
                System.out.println("Subtotal PHP " + cartSubtotal(prices, cart) + ".00");
            } else if (op == 4) {
                if (cartItemCount(cart) == 0) {
                    System.out.println("Cannot check out an empty cart.");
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

                System.out.println("Subtotal PHP " + pesos(subtotalCentavos)
                        + " Discount PHP " + pesos(discountCentavos)
                        + " Total PHP " + pesos(totalCentavos));

                int cash = readInt("Cash payment in whole pesos: ", 0, 10000000);
                long cashCentavos = cash * 100L;
                if (cashCentavos < totalCentavos) {
                    System.out.println("Insufficient payment. Cart and stock unchanged.");
                    continue;
                }

                // Payment successful: deduct stock only now
                for (int i = 0; i < names.length; i++) {
                    stock[i] -= cart[i];
                }

                System.out.println("RECEIPT");
                for (int i = 0; i < names.length; i++) {
                    if (cart[i] > 0) {
                        System.out.println(names[i] + " x " + cart[i] + " remaining stock=" + stock[i]);
                    }
                }
                System.out.println("Paid PHP " + pesos(cashCentavos)
                        + " Change PHP " + pesos(cashCentavos - totalCentavos));
                saleOver = true;
            } else {
                System.out.println("Sale cancelled. Stock unchanged.");
                saleOver = true;
            }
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

    // centavos -> "1100.00"
    static String pesos(long centavos) {
        return (centavos / 100) + "." + String.format("%02d", centavos % 100);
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
        int initialTotal = grandTotal(stock);

        boolean running = true;
        while (running) {
            System.out.println("1 Transfer  2 Stock  3 History  0 Exit");
            int op = readInt("Choice: ", 0, 3);

            if (op == 1) {
                int src = readInt("Source warehouse: ", 1, 3) - 1;
                int dst = readInt("Destination warehouse: ", 1, 3) - 1;
                int prod = readInt("Product: ", 1, 4) - 1;
                int qty = readInt("Quantity: ", 1, 1000);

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
                    stock[src][prod] -= qty;
                    stock[dst][prod] += qty;
                    history[historyCount][0] = src + 1;
                    history[historyCount][1] = dst + 1;
                    history[historyCount][2] = prod + 1;
                    history[historyCount][3] = qty;
                    historyCount++;
                    System.out.println("Transfer recorded.");
                    printConserved(stock, initialTotal);
                }
            } else if (op == 2) {
                for (int r = 0; r < stock.length; r++) {
                    System.out.print("Warehouse " + (r + 1) + ":");
                    for (int c = 0; c < stock[r].length; c++) {
                        System.out.print(" " + stock[r][c]);
                    }
                    System.out.println();
                }
                for (int c = 0; c < stock[0].length; c++) {
                    int sum = 0;
                    for (int r = 0; r < stock.length; r++) {
                        sum += stock[r][c];
                    }
                    System.out.println("Product " + (c + 1) + " total=" + sum);
                }
                printConserved(stock, initialTotal);
            } else if (op == 3) {
                if (historyCount == 0) {
                    System.out.println("No transfers yet.");
                }
                for (int i = 0; i < historyCount; i++) {
                    System.out.println((i + 1) + " from=" + history[i][0] + " to=" + history[i][1]
                            + " product=" + history[i][2] + " quantity=" + history[i][3]);
                }
                printConserved(stock, initialTotal);
            } else {
                running = false;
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

    static void printConserved(int[][] stock, int initialTotal) {
        int total = grandTotal(stock);
        System.out.println("Stock conserved: " + (total == initialTotal) + " total=" + total);
    }

    // ==================================================================
    // PROGRAM 8: Student Performance Analyzer (1D + 2D)
    // ==================================================================
    static void program8() {
        System.out.println("--- Program 8: Student Performance Analyzer ---");
        int subjects = 4;
        int n = readInt("Students: ", 2, 10);
        int[][] marks = new int[n][subjects];

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < subjects; c++) {
                marks[r][c] = readInt("Student " + (r + 1) + " subject " + (c + 1) + ": ", 0, 100);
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

        for (int i = 0; i < n; i++) {
            int s = order[i];
            System.out.printf("Rank %d Student %d Average %.2f %s%n", rank[s], s + 1, average[s],
                    qualified[s] ? "Qualified" : "Not Qualified");
        }

        int lowestSum = subjectSum[0];
        for (int c = 0; c < subjects; c++) {
            System.out.printf("Subject %d average %.2f%n", c + 1, subjectSum[c] / (double) n);
            if (subjectSum[c] < lowestSum) {
                lowestSum = subjectSum[c];
            }
        }
        // Ties are compared using the integer sums so there are no rounding problems.
        System.out.print("Lowest average subject: ");
        boolean first = true;
        for (int c = 0; c < subjects; c++) {
            if (subjectSum[c] == lowestSum) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(c + 1);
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
            System.out.println("1 Book group  2 Cancel ID  3 Display  0 Exit");
            int op = readInt("Choice: ", 0, 3);

            if (op == 1) {
                int size = readInt("Group size: ", 1, 8);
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
                    System.out.println("No row has " + size + " consecutive free seats. Nothing changed.");
                } else {
                    for (int k = 0; k < size; k++) {
                        seats[foundRow][foundCol + k] = nextId;
                    }
                    System.out.println("Booking " + nextId + " row " + (foundRow + 1)
                            + " seats " + (foundCol + 1) + " to " + (foundCol + size));
                    nextId++;
                }
                printTheater(seats);
            } else if (op == 2) {
                int id = readInt("Booking ID: ", 1, Integer.MAX_VALUE);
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
                    System.out.println("Unknown or already cancelled booking ID. Nothing changed.");
                } else {
                    System.out.println("Cancelled seats: " + freed);
                }
                printTheater(seats);
            } else if (op == 3) {
                printTheater(seats);
            } else {
                running = false;
            }
        }
    }

    static void printTheater(int[][] seats) {
        int available = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                System.out.printf("%3d", seats[r][c]);
                if (seats[r][c] == 0) {
                    available++;
                }
            }
            System.out.println();
        }
        System.out.println("Available seats: " + available);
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
            for (int p = 0; p < products; p++) {
                System.out.println("Day " + (d + 1) + " product " + (p + 1));
                received[p][d] = readInt("Delivery: ", 0, 1000);
                demand[p][d] = readInt("Demand: ", 0, 1000);

                int available = stock[p] + received[p][d]; // delivery is added BEFORE demand
                if (demand[p][d] < available) {
                    sold[p][d] = demand[p][d];
                } else {
                    sold[p][d] = available;
                }
                closing[p][d] = available - sold[p][d];
                stock[p] = closing[p][d]; // unmet demand is lost, never carried forward

                System.out.println("Sold=" + sold[p][d] + " Lost=" + (demand[p][d] - sold[p][d])
                        + " Closing=" + closing[p][d]);
            }
        }

        int[] dayRevenue = new int[days];
        for (int p = 0; p < products; p++) {
            int unitsSold = 0;
            int lostUnits = 0;
            int delivered = 0;
            for (int d = 0; d < days; d++) {
                unitsSold += sold[p][d];
                lostUnits += demand[p][d] - sold[p][d];
                delivered += received[p][d];
                dayRevenue[d] += sold[p][d] * price[p];
            }
            int revenue = unitsSold * price[p];
            boolean balanced = (opening[p] + delivered - unitsSold) == closing[p][days - 1];

            System.out.println("Product " + (p + 1) + " sold=" + unitsSold + " lost=" + lostUnits
                    + " revenue PHP " + revenue + " final=" + stock[p] + " balanced=" + balanced);
            if (stock[p] <= reorder[p]) {
                System.out.println("LOW STOCK product " + (p + 1));
            }
        }

        int highest = dayRevenue[0];
        for (int d = 0; d < days; d++) {
            System.out.println("Day " + (d + 1) + " revenue PHP " + dayRevenue[d]);
            if (dayRevenue[d] > highest) {
                highest = dayRevenue[d];
            }
        }
        System.out.print("Highest revenue day: ");
        boolean first = true;
        for (int d = 0; d < days; d++) {
            if (dayRevenue[d] == highest) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(d + 1);
                first = false;
            }
        }
        System.out.println();
    }
}
