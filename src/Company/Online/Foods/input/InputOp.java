package Company.Online.Foods.input;

import Company.Online.Foods.views.ViewsOp;

import java.math.BigDecimal;
import java.util.Scanner;

public class InputOp {

    private static final Scanner scanner = new Scanner(System.in);

    // ---------- TEXT ----------
    public static String getText(String label) {
        while (true) {
            ViewsOp.print(label + " -> ", false);
            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }
            ViewsOp.print("Input cannot be empty. Please try again.", true);
        }
    }

    // ---------- BOOLEAN ----------
    public static boolean getBoolean(String label) {
        while (true) {
            ViewsOp.print(label + " (true/false) -> ", false);
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("true")) {
                return true;
            } else if (input.equalsIgnoreCase("false")) {
                return false;
            }

            ViewsOp.print("Invalid input! Please enter true or false.", true);
        }
    }

    // ---------- MONEY ----------
    public static BigDecimal getMoney(String label) {
        while (true) {
            ViewsOp.print(label + " -> ", false);
            String input = scanner.nextLine().trim();

            try {
                BigDecimal money = new BigDecimal(input);
                if (money.compareTo(BigDecimal.ZERO) >= 0) {
                    return money;
                }
                ViewsOp.print("Amount must be greater than or equal to 0.", true);
            } catch (NumberFormatException e) {
                ViewsOp.print("Invalid amount! Please enter a valid number.", true);
            }
        }
    }

    // ---------- INTEGER ----------
    public static Integer getInteger(String label) {
        while (true) {
            ViewsOp.print(label + " -> ", false);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                ViewsOp.print("Invalid number! Please enter an integer.", true);
            }
        }
    }

    // ---------- DOUBLE ----------
    public static Double getDouble(String label) {
        while (true) {
            ViewsOp.print(label + " -> ", false);
            String input = scanner.nextLine().trim();

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                ViewsOp.print("Invalid number! Please enter a decimal value.", true);
            }
        }
    }

    public static String getOptionalText(String label) {
        ViewsOp.print(label + " (Enter to skip) -> ", false);
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? null : input;
    }
    public static Integer getOptionalInteger(String label) {
        ViewsOp.print(label + " (Enter to skip) -> ", false);
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) return null;

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            ViewsOp.print("Invalid number! Skipped.", true);
            return null;
        }
    }
    public static BigDecimal getOptionalMoney(String label) {
        ViewsOp.print(label + " (Enter to skip) -> ", false);
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) return null;

        try {
            return new BigDecimal(input);
        } catch (NumberFormatException e) {
            ViewsOp.print("Invalid amount! Skipped.", true);
            return null;
        }
    }
    public static Boolean getOptionalBoolean(String label) {
        ViewsOp.print(label + " (true/false, Enter to skip) -> ", false);
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) return null;

        if (input.equalsIgnoreCase("true")) return true;
        if (input.equalsIgnoreCase("false")) return false;

        ViewsOp.print("Invalid value! Skipped.", true);
        return null;
    }


}
