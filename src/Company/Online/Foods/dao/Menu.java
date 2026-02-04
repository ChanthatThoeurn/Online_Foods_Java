package Company.Online.Foods.dao;

import Company.Online.Foods.model.MenuModel;

import java.util.List;

public interface Menu {
    List<MenuModel> getAllMenu();
    int insertMenu(MenuModel menuModel);
    MenuModel searchMenuById(int id);
    int updateMenu(MenuModel menuModel);
    int deleteMenu(int id);
}
