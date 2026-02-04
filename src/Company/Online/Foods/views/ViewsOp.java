    package Company.Online.Foods.views;

    import Company.Online.Foods.model.MenuModel;
    import Company.Online.Foods.model.OrderModel;
    import org.nocrala.tools.texttablefmt.BorderStyle;
    import org.nocrala.tools.texttablefmt.CellStyle;
    import org.nocrala.tools.texttablefmt.Table;

    import java.time.format.DateTimeFormatter;
    import java.util.List;

    public class ViewsOp {
        private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        // ---------------- Generic print ----------------
        public static void print(String text, boolean isNewLine) {
            if (isNewLine) System.out.println(text);
            else System.out.print(text);
        }

        public static void printHeader(String text) {
            Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            table.addCell(text);
            print(table.render(), true);
        }
        //Option admin and customer
        public static void printOption() {
            CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
            Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            table.setColumnWidth(0, 50, 100);
            table.addCell("[=== Admin Menu ===]",cellStyle);
            table.addCell("[1] -> Admin", cellStyle);
            table.addCell("    [2] -> Customer", cellStyle);
            table.addCell("[0] -> Exite", cellStyle);

            print(table.render(), true);
        }
        public static void printSearchOption() {
            CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
            Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            table.setColumnWidth(0, 50, 100);
            table.addCell("[=== Search Option ===]",cellStyle);
            table.addCell("[1] -> Search by Order ID", cellStyle);
            table.addCell("[2] -> Search by Phone Number", cellStyle);
            table.addCell("[3] -> Search by Payment Status", cellStyle);
            table.addCell("[0] -> Exite", cellStyle);

            print(table.render(), true);
        }

        // ---------------- Admin Menu ----------------
        public static void printMenus() {
            CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.left);
            Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            table.setColumnWidth(0, 50, 100);
            table.addCell("[=== Admin Menu ===]",cellStyle);
            table.addCell("[1] -> View All Menu", cellStyle);
            table.addCell("[2] -> Search Menu ", cellStyle);
            table.addCell("[3] -> Add Menu", cellStyle);
            table.addCell("[4] -> Update Menu", cellStyle);
            table.addCell("[5] -> Delete Menu", cellStyle);
            table.addCell("[6] -> View All Orders", cellStyle);
            table.addCell("[0] -> Back", cellStyle);
            print(table.render(), true);
        }

        // Customer menu
        public static void printCustomerMenus() {
            CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.left);
            Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            table.setColumnWidth(0, 50, 100);
            table.addCell("[=== CUSTOMER MENU ===]",cellStyle);
            table.addCell("[1] -> Register", cellStyle);
            table.addCell("[2] -> Login", cellStyle);
            table.addCell("[0] -> Back", cellStyle);
            print(table.render(), true);
        }
        public static void printCustomerMenusLogin() {
            CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.left);
            Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            table.setColumnWidth(0, 50, 100);
            table.addCell("[=== CUSTOMER  ===]",cellStyle);
            table.addCell("[1] -> Browse Menu", cellStyle);
            table.addCell("[2] -> Add To Cart", cellStyle);
            table.addCell("[3] -> View Cart", cellStyle);
            table.addCell("[4] -> Checkout", cellStyle);
            table.addCell("[5] -> Order History", cellStyle);
            table.addCell("[0] -> Back", cellStyle);
            print(table.render(), true);
        }
        // ---------------- Menu Table ----------------
        public static void printMenuList(List<MenuModel> menuList) {
            if (menuList == null || menuList.isEmpty()) {
                System.out.println("No menu items available ❌");
                return;
            }

            Table table = new Table(10, BorderStyle.UNICODE_ROUND_BOX_WIDE);

            // Table Header
            table.addCell("ID");
            table.addCell("Name");
            table.addCell("Description");
            table.addCell("Category");
            table.addCell("Price");
            table.addCell("Available");
            table.addCell("Time Cooking");
            table.addCell("Deleted");
            table.addCell("Created At");
            table.addCell("Updated At");

            for (MenuModel menu : menuList) {
                table.addCell(menu.getItemId() != null ? menu.getItemId().toString() : "N/A");
                table.addCell(menu.getItemName() != null ? menu.getItemName() : "N/A");
                table.addCell(menu.getDescription() != null ? menu.getDescription() : "N/A");
                table.addCell(menu.getCategory() != null ? menu.getCategory() : "N/A");
                table.addCell(menu.getPrice() != null ? menu.getPrice().toString() : "0.00");
                table.addCell(menu.getAvailable() ? "Yes" : "No");
                table.addCell(menu.getDurationCooking() != null ? menu.getDurationCooking().toString() + " min" : "N/A");
                table.addCell(menu.getDeleted() ? "Yes" : "No");
                table.addCell(menu.getCreateAt() != null ? menu.getCreateAt().format(DATE_FMT) : "N/A");
                table.addCell(menu.getUpdateAt() != null ? menu.getUpdateAt().format(DATE_FMT) : "N/A");
            }
            print(table.render(), true);
        }
        // ---------------- Order Table ----------------
        public static void printOrderList(List<OrderModel> orderList) {
            if (orderList == null || orderList.isEmpty()) {
                System.out.println("No orders found ❌");
                return;
            }
            Table table = new Table(10, BorderStyle.UNICODE_ROUND_BOX_WIDE);
            // Table Header
            table.addCell("Order ID");
            table.addCell("Item ID");
            table.addCell("Customer");
            table.addCell("Phone");
            table.addCell("Amount");
            table.addCell("Status");
            table.addCell("Payment");
            table.addCell("Deleted");
            table.addCell("Created At");
            table.addCell("Updated At");

            for (OrderModel order : orderList) {
                table.addCell(order.getOrderId() != null ? order.getOrderId().toString() : "N/A");
                table.addCell(order.getItemId() != null ? order.getItemId().toString() : "N/A");
                table.addCell(order.getCustomerName() != null ? order.getCustomerName() : "N/A");
                table.addCell(order.getCustomerPhone() != null ? order.getCustomerPhone() : "N/A");
                table.addCell(order.getTotalAmount() != null ? order.getTotalAmount().toString() : "0.00");
                table.addCell(order.getOrderStatus() != null ? order.getOrderStatus() : "N/A");
                table.addCell(order.getPaymentStatus() != null ? order.getPaymentStatus() : "N/A");
                table.addCell(order.getDeleted() != null && order.getDeleted() ? "Yes" : "No");
                table.addCell(order.getCreatedAt() != null ? order.getCreatedAt().format(DATE_FMT) : "N/A");
                table.addCell(order.getUpdatedAt() != null ? order.getUpdatedAt().format(DATE_FMT) : "N/A");
            }

            print(table.render(), true);
        }
    }
