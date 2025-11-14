package KI306.Stebivka.Lab6;

/**
 * Інтерфейс для всіх типів товарів.
 */
interface Goods extends Comparable<Goods> {

    /**
     * Отримує ціну товару.
     * @return ціна
     */
    int getPrice();

    /**
     * Встановлює нову ціну.
     * @param price нова ціна
     */
    void setPrice(int price);

    /**
     * Друкує інформацію про товар.
     */
    void print();
}
