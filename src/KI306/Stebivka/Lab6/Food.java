package KI306.Stebivka.Lab6;

import java.time.LocalDate;

/**
 * Клас, що представляє харчові товари.
 */
class Food implements Goods {

    /** Назва продукту */
    private String FoodName;

    /** Ціна продукту */
    private int price;

    /** Дата закінчення терміну придатності */
    private LocalDate expiryDate;

    /**
     * Конструктор харчових продуктів.
     * @param FoodName назва
     * @param price ціна
     * @param expiryDate термін придатності
     */
    public Food(String FoodName, int price, LocalDate expiryDate) {
        this.FoodName = FoodName;
        this.price = price;
        this.expiryDate = expiryDate;
    }

    /**
     * Отримує назву продукту.
     * @return назва
     */
    public String getName() {
        return FoodName;
    }

    /**
     * Встановлює нову назву.
     * @param FoodName нова назва
     */
    public void setName(String FoodName) {
        this.FoodName = FoodName;
    }

    /** {@inheritDoc} */
    public int getPrice() {
        return price;
    }

    /** {@inheritDoc} */
    public void setPrice(int price) {
        this.price = price;
    }

    /**
     * Отримує дату закінчення терміну придатності.
     * @return expiryDate дата
     */
    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    /**
     * Встановлює нову дату придатності.
     * @param expiryDate нова дата
     */
    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    /** {@inheritDoc} */
    public int compareTo(Goods g) {
        return Integer.compare(price, g.getPrice());
    }

    /** {@inheritDoc} */
    public void print() {
        System.out.print("Food Name: " + FoodName);
        System.out.print(", Price: " + price);
        System.out.print(", Expiry Date: " + expiryDate + ";\n");
    }
}
