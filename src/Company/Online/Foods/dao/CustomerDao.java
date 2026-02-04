package Company.Online.Foods.dao;

import Company.Online.Foods.model.CustomerModel;

public interface CustomerDao {

    int register(CustomerModel customer);

    CustomerModel login(String username, String password);
}
