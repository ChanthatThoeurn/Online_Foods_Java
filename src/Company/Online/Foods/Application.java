package Company.Online.Foods;

import Company.Online.Foods.config.DbConfig;
import Company.Online.Foods.dao.*;
import Company.Online.Foods.input.InputOp;
import Company.Online.Foods.model.CustomerModel;
import Company.Online.Foods.model.MenuModel;
import Company.Online.Foods.model.OrderModel;
import Company.Online.Foods.views.ViewsOp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Application {
    private Menu menu;
    private Order order;
    private CustomerModel currentCustomer;
    private final CustomerDao customerDao = new CustomerImp();
    private final List<MenuModel> cart = new ArrayList<>();
    public static void main(String[] args) {
        DbConfig.init();
        new Application().mainMenu();
    }
    // ================= MAIN MENU =================
    private void mainMenu() {
        while (true) {
            ViewsOp.printOption();
            int option = InputOp.getInteger("Input Option: ");

            switch (option) {
                case 1 -> runAdminMenu();
                case 2 -> customerMenu();
                case 0 -> System.exit(0);
                default -> System.out.println("Invalid option ❌");
            }
        }
    }
    // ================= ADMIN MENU =================
    private void runAdminMenu() {
        menu = new MenuImp();
        order = new OrderImp();

        // Simple hardcoded admin login (optional)
        String adminPass = InputOp.getText("Enter Admin password: ");
        if (!adminPass.equals("admin123")) {
            System.out.println("Incorrect password ❌");
            return;
        }

        boolean back = true;
        while (back) {
            ViewsOp.printMenus();
            int option = InputOp.getInteger("Enter option: ");

            switch (option) {
                case 1 -> ViewsOp.printMenuList(menu.getAllMenu());
                case 2 -> searchMenuById();
                case 3 -> addMenu();
                case 4 -> updateMenu();
                case 5 -> deleteMenu();
                case 6 -> ViewsOp.printOrderList(order.getAllOrders());
                case 0 -> back = false;
                default -> System.out.println("Invalid option ❌");
            }
        }
    }
    // ================= CUSTOMER MENU =================
    private void customerMenu() {
        menu = new MenuImp();
        order = new OrderImp();
        boolean back = true;

        while (back) {
            ViewsOp.printCustomerMenus();
            int option = InputOp.getInteger("Input Option: ");

            switch (option) {
                case 1 -> registerCustomer();
                case 2 -> loginCustomer();
                case 0 -> back = false;
                default -> System.out.println("Invalid option ❌");
            }
        }
    }
    private void customerMenuLogin() {
        menu = new MenuImp();
        order = new OrderImp();
        boolean back = true;

        while (back) {
            ViewsOp.printCustomerMenusLogin();
            int option = InputOp.getInteger("Input Option: ");

            switch (option) {
                case 1 -> browseMenu();
                case 2 -> addToCart();
                case 3 -> viewCart();
                case 4 -> checkout();
                case 5 -> viewOrderHistory();
                case 0 -> back = false;
                default -> System.out.println("Invalid option ❌");
            }
        }
    }
    // ================= AUTH =================
    private void registerCustomer() {
        System.out.println("\n--- REGISTER ---");

        String name = InputOp.getText("Name: ");
        String phone = InputOp.getText("Phone: ");
        String password = InputOp.getText("Password: ");

        // ================= PHONE VALIDATION =================
        if (!phone.matches("\\d+")) {
            System.out.println("Phone number must contain only digits ❌");
            return;
        }

        if (phone.length() < 9 || phone.length() > 10) {
            System.out.println("Phone number must be 9 or 10 digits ❌");
            return;
        }
        // ====================================================

        CustomerModel customer = new CustomerModel(name, phone, password);
        int result = customerDao.register(customer);

        if (result > 0) {
            System.out.println("Register successful ✅");
            // FIXED: login by phone, not name
            currentCustomer = customerDao.login(phone, password);
        } else {
            System.out.println("Register failed ❌");
        }
    }
    private void loginCustomer() {
        System.out.println("\n--- LOGIN ---");
        String username = InputOp.getText("Username: ");
        String password = InputOp.getText("Password: ");

        currentCustomer = customerDao.login(username, password);

        if (currentCustomer != null) {
            System.out.println("Welcome " + currentCustomer.getUsername() + " ✅");
            customerMenuLogin();
        } else {
            System.out.println("Login failed ❌");
        }
    }
    // ================= MENU =================
    private void browseMenu() {
        System.out.println("\n--- AVAILABLE MENU ---");
        List<MenuModel> list = menu.getAllMenu()
                .stream()
                .filter(MenuModel::getAvailable)
                .toList();

        ViewsOp.printMenuList(list);
    }
    // ================= CART =================
    private void addToCart() {
        if (currentCustomer == null) {
            System.out.println("Please login first ❌");
            return;
        }

        browseMenu();
        int itemId = InputOp.getInteger("Enter Item ID: ");
        MenuModel item = menu.searchMenuById(itemId);

        if (item == null || !item.getAvailable()) {
            System.out.println("Invalid item ❌");
            return;
        }

        cart.add(item);
        System.out.println(item.getItemName() + " added to cart ✅");
    }
    private void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty ❌");
            return;
        }

        System.out.println("\n--- YOUR CART ---");
        ViewsOp.printMenuList(cart);

        BigDecimal total = cart.stream()
                .map(MenuModel::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("Total Amount: $" + total);
    }
    private void checkout() {
        if (currentCustomer == null) {
            System.out.println("Please login first! 🔒");
            return;
        }
        if (cart.isEmpty()) {
            System.out.println("Cart is empty! 🛒");
            return;
        }

        BigDecimal finalTotal = BigDecimal.ZERO;
        List<OrderModel> ordersToProcess = new ArrayList<>();

        for (MenuModel item : cart) {
            // Fetch fresh data from DB to prevent price fraud
            MenuModel liveItem = menu.searchMenuById(item.getItemId());

            if (liveItem == null || !liveItem.getAvailable() || liveItem.getDeleted()) {
                System.out.println("⚠️ Warning: " + item.getItemName() + " is no longer available and was removed.");
                continue;
            }

            OrderModel o = new OrderModel();
            o.setItemId(liveItem.getItemId());
            o.setCustomerName(currentCustomer.getUsername());
            o.setCustomerPhone(currentCustomer.getPhone());
            o.setTotalAmount(liveItem.getPrice()); // Use LIVE price from DB
            o.setOrderStatus("PENDING");

            ordersToProcess.add(o);
            finalTotal = finalTotal.add(liveItem.getPrice());
        }

        System.out.println("\n--- FINAL CHECKOUT ---");
        System.out.println("Total Items: " + ordersToProcess.size());
        System.out.println("Total Amount to Pay: $" + finalTotal);

        String payConfirm = InputOp.getText("Confirm Order? (Y/N): ");
        if (payConfirm.equalsIgnoreCase("Y")) {
            boolean payNow = InputOp.getText("Pay now? (Y/N): ").equalsIgnoreCase("Y");
            String pStatus = payNow ? "PAID" : "UNPAID";

            for (OrderModel o : ordersToProcess) {
                o.setPaymentStatus(pStatus);
                order.createOrder(o);
            }

            cart.clear();
            System.out.println("Order successful! ✅ Total paid: $" + finalTotal);
        } else {
            System.out.println("Order cancelled. Items remain in cart.");
        }
    }
    // ================= ORDER HISTORY =================
    private void viewOrderHistory() {
        if (currentCustomer == null) {
            System.out.println("Please login first ❌");
            return;
        }
        List<OrderModel> history =
                order.searchOrders(currentCustomer.getPhone(), null);
        if (history.isEmpty()) {
            System.out.println("No orders found ❌");
        } else {
            ViewsOp.printOrderList(history);
        }
    }
    // ================= ADMIN HELPERS =================
    private void searchOrderById() {
        int id = InputOp.getInteger("Order ID: ");
        OrderModel o = order.searchOrderById(id);

        if (o != null) {
            ViewsOp.printOrderList(List.of(o));
        } else {
            System.out.println("Order not found ❌");
        }
    }
    private void searchOrderByPhone() {
        String phone = InputOp.getText("Customer Phone: ");

        if (!phone.matches("\\d+")) {
            System.out.println("Phone must be numeric ❌");
            return;
        }

        List<OrderModel> list = order.searchOrders(phone, null);

        if (list.isEmpty()) {
            System.out.println("No orders found ❌");
        } else {
            ViewsOp.printOrderList(list);
        }
    }
    private void searchOrderByPayment() {
        System.out.println("Payment Status Options:");
        System.out.println("1. PAID");
        System.out.println("2. UNPAID");

        int choice = InputOp.getInteger("Choose: ");

        String status;
        if (choice == 1) status = "PAID";
        else if (choice == 2) status = "UNPAID";
        else {
            System.out.println("Invalid choice ❌");
            return;
        }

        List<OrderModel> list = order.searchOrders(null, status);

        if (list.isEmpty()) {
            System.out.println("No orders found ❌");
        } else {
            ViewsOp.printOrderList(list);
        }
    }
    private void searchMenuById() {
        boolean back = true;

        while (back) {
            ViewsOp.printSearchOption();
            int option = InputOp.getInteger("Choose option: ");

            switch (option) {
                case 1 -> searchOrderById();
                case 2 -> searchOrderByPhone();
                case 3 -> searchOrderByPayment();
                case 0 -> back = false;
                default -> System.out.println("Invalid option ❌");
            }
        }
    }
    private void addMenu() {
        String name = InputOp.getText("Name: ");
        String desc = InputOp.getText("Description: ");
        String cat = InputOp.getText("Category: ");
        BigDecimal price = InputOp.getMoney("Price: ");
        int time = InputOp.getInteger("Cooking Time: ");

        MenuModel m = new MenuModel(
                name, desc, cat, price, time,
                true, false,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        System.out.println(menu.insertMenu(m) > 0 ? "Added ✅" : "Failed ❌");
    }
    private void updateMenu() {
        int id = InputOp.getInteger("Menu ID: ");
        MenuModel m = menu.searchMenuById(id);

        if (m == null) {
            System.out.println("Menu not found ❌");
            return;
        }

        String name = InputOp.getOptionalText("New Name");
        if (name != null) m.setItemName(name);

        String desc = InputOp.getOptionalText("New Description");
        if (desc != null) m.setDescription(desc);

        String cat = InputOp.getOptionalText("New Category");
        if (cat != null) m.setCategory(cat);

        BigDecimal price = InputOp.getOptionalMoney("New Price");
        if (price != null) m.setPrice(price);

        Integer time = InputOp.getOptionalInteger("New Cooking Time");
        if (time != null) m.setDurationCooking(time);

        Boolean available = InputOp.getOptionalBoolean("Available");
        if (available != null) m.setAvailable(available);

        System.out.println(menu.updateMenu(m) > 0 ? "Updated ✅" : "Failed ❌");
    }

    private void deleteMenu() {
        int id = InputOp.getInteger("Menu ID: ");

        String confirm = InputOp.getText("Confirm delete [Y/N]: ");

        if (confirm.equalsIgnoreCase("Y")) {
            System.out.println(
                    menu.deleteMenu(id) > 0 ? "Deleted ✅" : "Failed ❌"
            );
        } else {
            System.out.println("Delete cancelled ❎");
        }
    }

}
