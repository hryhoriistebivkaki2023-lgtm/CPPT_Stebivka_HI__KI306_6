package KI306.Stebivka.Lab6;

import java.time.LocalDate;

/**
 * @author Stebivka
 * Головний клас-драйвер, який демонструє роботу системи збереження товарів.
 */
class Storage_of_goodsDriver {
    /**
     * Точка входу в програму.
     * @param args аргументи командного рядка
     */
    public static void main(String[] args)
    {
        Storage_of_goods<? super Goods> product = new Storage_of_goods<>();

        product.AddProduct(new Household_products("Фарба", 200));
        product.AddProduct(new Food("Випічка", 50, LocalDate.parse("2025-11-12")));
        product.AddProduct(new Household_products("Ганчірка", 150));
        product.AddProduct(new Household_products("Мило", 80));
        product.AddProduct(new Food("Яблуко", 25, LocalDate.parse("2025-12-01")));

        product.DeleteProduct(0);

        System.out.println("------------------------------------------------------");
        for (int i = 0; i < 5; i++) {
            product.PrintAll(i);
        }

        Goods res = product.findMax();
        System.out.print("The greatest price in Storage is: ");
        res.print();
    }
}
