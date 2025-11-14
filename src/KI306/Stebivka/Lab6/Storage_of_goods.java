package KI306.Stebivka.Lab6;

import java.util.ArrayList;

/**
 * Узагальнений клас для збереження товарів.
 * @param <T> тип елементів, що є нащадками інтерфейсу Goods
 */
class Storage_of_goods<T extends Goods> {

    /** Список товарів */
    private ArrayList<T> arr;

    /** Конструктор, що ініціалізує внутрішній список */
    public Storage_of_goods() {
        arr = new ArrayList<>();
    }

    /**
     * Пошук товару з максимальною ціною.
     * @return елемент з найбільшою ціною або null, якщо список порожній
     */
    public T findMax() {
        if (!arr.isEmpty()) {
            T max = arr.getFirst();
            for (int i = 1; i < arr.size(); i++) {
                if (arr.get(i).compareTo(max) > 0)
                    max = arr.get(i);
            }
            return max;
        }
        return null;
    }

    /**
     * Додає товар у сховище.
     * @param data товар для додавання
     */
    public void AddProduct(T data) {
        arr.add(data);
        System.out.print("Element added: ");
        data.print();
    }

    /**
     * Видаляє товар за індексом.
     * @param i індекс елемента
     */
    public void DeleteProduct(int i) {
        arr.remove(i);
    }

    /**
     * Друкує інформацію про товар за індексом.
     * @param i індекс товару
     */
    public void PrintAll(int i) {
        arr.get(i).print();
    }
}
