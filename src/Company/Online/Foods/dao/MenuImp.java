package Company.Online.Foods.dao;

import Company.Online.Foods.config.DbConfig;
import Company.Online.Foods.model.MenuModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuImp implements Menu    {
   private final Connection conn;
    public MenuImp(){
        conn = DbConfig.getInstance();
    }
    @Override
    public List<MenuModel> getAllMenu() {
        try {
            // Step 4 Create statement object
            Statement stmt = conn.createStatement();

            // Step 5 Execute query
            final String SQL = """
                    SELECT *
                    FROM menu
                    ORDER BY item_id DESC 
                    """;
            // step 6 Handle
         ResultSet rs = stmt.executeQuery(SQL);

         // output data
            List<MenuModel> menu = new ArrayList<>();
            while (rs.next()){
                MenuModel menus = new MenuModel();
                menus.setItemId(rs.getInt("item_id"));
                menus.setItemName(rs.getString("item_name"));
                menus.setDescription(rs.getString("description"));
                menus.setCategory(rs.getString("category"));
                menus.setPrice(rs.getBigDecimal("price"));
                menus.setAvailable(rs.getBoolean("is_available"));
                menus.setDurationCooking(rs.getInt("duration_cooking"));
                menus.setDeleted(rs.getBoolean("is_deleted"));

                // ✅ FIXED column names
                menus.setCreateAt(
                        rs.getTimestamp("created_at").toLocalDateTime()
                );
                menus.setUpdateAt(
                        rs.getTimestamp("updated_at").toLocalDateTime()
                );

                menu.add(menus);
            }
            return menu;
        }catch (SQLException e){
            System.out.println("SQL error..."+e.getMessage());
        }
        return List.of();
    }

    @Override
    public int insertMenu(MenuModel menuModel) {
        try {
            final String SQL = """
                    INSERT INTO menu (item_name, description, category, price, is_available, duration_cooking)
                    VALUES(?,?,?,?,?,?)
                    """;
            PreparedStatement pstm = conn.prepareStatement(SQL);
            pstm.setString(1, menuModel.getItemName());
            pstm.setString(2, menuModel.getDescription());
            pstm.setString(3, menuModel.getCategory());
            pstm.setBigDecimal(4, menuModel.getPrice());
            pstm.setBoolean(5,menuModel.getAvailable());
            pstm.setInt(6,menuModel.getDurationCooking());

            return pstm.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return 0;
    }

    @Override
    public MenuModel searchMenuById(int id) {

        final String SQL = """
            SELECT *
            FROM menu
            WHERE item_id = ? AND is_deleted = false
            """;

        try (PreparedStatement pstm = conn.prepareStatement(SQL)) {

            pstm.setInt(1, id);
            ResultSet rs = pstm.executeQuery();

            if (rs.next()) {
                MenuModel menu = new MenuModel();
                menu.setItemId(rs.getInt("item_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setCategory(rs.getString("category"));
                menu.setPrice(rs.getBigDecimal("price"));
                menu.setAvailable(rs.getBoolean("is_available"));
                menu.setDurationCooking(rs.getInt("duration_cooking"));
                return menu;
            }

        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }

        return null;
    }

    @Override
    public int updateMenu(MenuModel menuModel) {
        try {
            final String SQL = """
                UPDATE menu
                SET item_name = ?,
                    description = ?,
                    category = ?,
                    price = ?,
                    is_available = ?,
                    duration_cooking = ?
                WHERE item_id = ? AND is_deleted = false
                """;

            PreparedStatement pstm = conn.prepareStatement(SQL);
            pstm.setString(1, menuModel.getItemName());
            pstm.setString(2, menuModel.getDescription());
            pstm.setString(3, menuModel.getCategory());
            pstm.setBigDecimal(4, menuModel.getPrice());
            pstm.setBoolean(5, menuModel.getAvailable());
            pstm.setInt(6, menuModel.getDurationCooking());
            pstm.setInt(7, menuModel.getItemId());

            return pstm.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }

    @Override
    public int deleteMenu(int id) {
        String sql = """
        UPDATE menu
        SET is_deleted = true
        WHERE item_id = ? AND is_deleted = false
    """;

        try (PreparedStatement ps = DbConfig.getInstance().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

}
