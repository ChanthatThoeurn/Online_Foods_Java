package Company.Online.Foods.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MenuModel {
    private Integer itemId;
    private String itemName;
    private String description;
    private String category;
    private BigDecimal price;
    private Integer durationCooking;
    private boolean isAvailable; // use primitive boolean
    private boolean isDeleted;   // use primitive boolean
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    public MenuModel() {}

    public MenuModel(String itemName, String description, String category,
                     BigDecimal price, Integer durationCooking,
                     boolean isAvailable, boolean isDeleted,
                     LocalDateTime createAt, LocalDateTime updateAt) {
        this.itemName = itemName;
        this.description = description;
        this.category = category;
        this.price = price;
        this.durationCooking = durationCooking;
        this.isAvailable = isAvailable;
        this.isDeleted = isDeleted;
        this.createAt = createAt;
        this.updateAt = updateAt;
    }

    public Integer getItemId() { return itemId; }
    public void setItemId(Integer itemId) { this.itemId = itemId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getDurationCooking() { return durationCooking; }
    public void setDurationCooking(Integer durationCooking) { this.durationCooking = durationCooking; }

    public boolean getAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public boolean getDeleted() { return isDeleted; }
    public void setDeleted(boolean deleted) { isDeleted = deleted; }

    public LocalDateTime getCreateAt() { return createAt; }
    public void setCreateAt(LocalDateTime createAt) { this.createAt = createAt; }

    public LocalDateTime getUpdateAt() { return updateAt; }
    public void setUpdateAt(LocalDateTime updateAt) { this.updateAt = updateAt; }
}
