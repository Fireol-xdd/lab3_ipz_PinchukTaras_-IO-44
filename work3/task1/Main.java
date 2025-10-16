package work3.task1;

/**
 * Клас main демонструє роботу Composite (CompositeNode)
 * Виводить результат: показує простий вираз-константу, вираз-змінну, складний вираз з двома підвиразами та вкладенй складний вираз
 */
public class Main {
    /**
     * Точка входу в прораму
     * Демонструє як стврорюються різні типи вузлів виразів
     * @param args
     */
    public static void main(String[] args) {


        System.out.println("<--- Прості вирази: константа --->");
        ExpressionNote constNode = new ConstantNode(5);


        System.out.println("\n<--- Прості вирази: змінна --->");
        ExpressionNote varNode = new VariableNode("x");


        System.out.println("\n<--- Складний вираз: (x + 5) --->");
        CompositeNode simpleExpr = new CompositeNode("+");
        simpleExpr.add(varNode);
        simpleExpr.add(constNode);
        System.out.println("Результат: " + simpleExpr.print());


        System.out.println("\n<--- Вкладений складний вираз: ((x + 5) * (y - 2)) --->");
        ExpressionNote y = new VariableNode("y");
        ExpressionNote two = new ConstantNode(2);

        CompositeNode minusExpr = new CompositeNode("-");
        minusExpr.add(y);
        minusExpr.add(two);

        CompositeNode multiplyExpr = new CompositeNode("*");
        multiplyExpr.add(simpleExpr);
        multiplyExpr.add(minusExpr);

        System.out.println("Результат: " + multiplyExpr.print());
    }
}
