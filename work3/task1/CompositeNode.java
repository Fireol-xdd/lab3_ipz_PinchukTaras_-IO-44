package work3.task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас CompositeNode виконує роль Composite
 */
public class CompositeNode implements ExpressionNote {
    /**
     * Оператор для поєднання підвиразів
     */
    private final String operator;
    /**
     * Список підвузлів
     */
    private final List<ExpressionNote> children = new ArrayList<>();

    /**
     * Створює новий вузол Composite з заданим оператором
     * @param operator поєднує підвирази
     */
    public CompositeNode(String operator) {
        this.operator = operator;
        System.out.println("Створено " + " з оператором '" + operator + "'");

    }

    /**
     * Додаємо підвираз до Composite
     * @param node підвираз, який додаєтсья
      */

    public void add(ExpressionNote node) {
        children.add(node);

    }

    /**
     * Формує та повертає текстове представлення виразу
     * @return рядок з математичним виразом
     */
    @Override
    public String print() {
        StringBuilder sb = new StringBuilder("(");
        boolean first = true;
        for (ExpressionNote child : children) {
            if (!first) sb.append(" ").append(operator).append(" ");
            sb.append(child.print());
            first = false;
        }
        sb.append(")");
        return sb.toString();
    }
}
