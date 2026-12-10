package praktikum.demo.Services;

public class MenuItems {
    private String menuName;
    private FoodCategory category;
    private int stock;
    private double price;

    public MenuItems(String menuName, FoodCategory category, int stock, double price) {
        this.menuName = menuName;
        this.category = category;
        this.stock = stock;
        this.price = price;
    }

    public String getMenuName() {
        return menuName;
    }

    public FoodCategory getCategory() {
        return category;
    }

    public int getStock() {
        return stock;
    }

    public double getPrice() {
        return price;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public void setCategory(FoodCategory category) {
        this.category = category;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void display() {
        System.out.println("------------------------");
        System.out.println("Name    : "+getMenuName());
        System.out.println("Category: "+getCategory());
        System.out.println("Stock   : "+getStock());
        System.out.println("Price   : "+getPrice());
        System.out.println("------------------------\n");
    }
}
