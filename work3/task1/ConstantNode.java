package work3.task1;

/**
 * Клас ConstantNode виконує роль Leaf
 * Представляє числову константу
 */
public class ConstantNode implements ExpressionNote {
    /**
     * Зазначення типу константи
     */
    private final double value;

    /**
     * Стволює константу з вказаним значенням
     * @param value це числове значення константи
     */
    public ConstantNode(double value) {
        this.value = value;
        System.out.println("Створено константу зі значенням - " + value);
    }

    /**
     *Повертає букву константи
     * @return рядок з значенням числа
     */
    @Override
    public String print() {
        return String.valueOf(value);
    }
}
