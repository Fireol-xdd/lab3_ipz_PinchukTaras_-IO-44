package work3.task2;
/**
 * Клас Line(він виконую роль Adaptee), що задає примітив лінію
*/
class Line {
    private int x1, y1, x2, y2;

    /**
     * Line конструктор, який задає початок та кінець лінії
     * @param x1 що задає x коодринату для початку лінії
     * @param y1 що задає y координату для початку лінії
     * @param x2 що заєжає x координату для кінця лінії
     * @param y2 що задає y координату для кінця лінії
     */
    public Line(int x1, int y1, int x2, int y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    /**
     * Метод Draw, який малює лінію з заданими координатами
     */
    public void draw() {
        System.out.println("Метод draw() класу Line з параметрами: " + "x1=" + x1 + ", y1=" + y1 + ", x2=" + x2 + ", y2=" + y2);
    }
}