package work3.task1;

/**
 * Клас VariableNode виконує роль Leaf
 * Представляє простий вираз змінну
 */
public class VariableNode implements ExpressionNote {
    /**
     * Задає ім'я змінної
     */
    private final String name;

    /**
     * Створює нову змінну з зазначеним ім'ям
     * @param name задає ім'я змінної
     */
    public VariableNode(String name) {
        this.name = name;
        System.out.println("Створено змінну з значенням - " + name);
    }

    /**
     * Повертає ім'я змінної як текстовий рядок
     * @return ім'я змінної
     */
    @Override
    public String print() {
        return name;
    }
}
