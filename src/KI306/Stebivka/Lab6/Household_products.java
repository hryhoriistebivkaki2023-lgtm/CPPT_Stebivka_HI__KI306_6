package KI306.Stebivka.Lab6;

/**
 * Клас, що представляє господарські товари.
 */
class Household_products implements Goods {

    /** Назва продукту */
    private String Household_productsName;

    /** Ціна продукту */
    private int price;

    /**
     * Конструктор.
     * @param Household_productsName назва
     * @param price ціна
     */
    public Household_products(String Household_productsName, int price) {
        this.Household_productsName = Household_productsName;
        this.price = price;
    }

    /**
     * Повертає назву товару.
     * @return назва
     */
    public String getHousehold_productsName() {
        return Household_productsName;
    }

    /**
     * Встановлює нову назву товару.
     * @param Household_productsName нова назва
     */
    public void setProgramName(String Household_productsName) {
        this.Household_productsName = Household_productsName;
    }

    /** {@inheritDoc} */
    public int getPrice() {
        return price;
    }

    /** {@inheritDoc} */
    public void setPrice(int price) {
        this.price = price;
    }

    /** {@inheritDoc} */
    public int compareTo(Goods g) {
        return Integer.compare(price, g.getPrice());
    }

    /** {@inheritDoc} */
    public void print() {
        System.out.print("Household Products Name: " + Household_productsName);
        System.out.print(", Product Price: " + price + ";\n");
    }
}
