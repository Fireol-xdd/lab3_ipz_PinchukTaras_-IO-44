package work3.task2;

/**
 * Клас RectanglAdapter (він виконує роль Adapter) який забезпечує малювання прямокутника з використанням функціонального класу Line
 */
class RectanglAdapter implements Shape {
    /**
     * cent erX задає x коодринату центра прямокутника(0)
     * centerY задаєє у кординату центар прямокутника(0)
     * width задає ширину прямокутника( в пікселях)
     * height задає ширину прямокутника ( в пікселях) _
     * screenWidth задає ширину екрана, яка буде використовуватися при переведенні в координати
     * screenHeight задає висоту екрана, яка буде використовуватися при переведенні в координати
     */
    private final int centerX, centerY, width, height;
    private final int screenWidth, screenHeight;

    /**
     * Створює об'єкт з вказаними параметрами прямокутника та параметрами екрана
     * @param centerX вказує координату Х центру прямокутника відносно центру екрана
     * @param centerY вказує координату У центру прямокутника відноснно центру екрана
     * @param width вказує ширину самого прямокутника
     * @param height вкарзує висоту самого прямокутника
     * @param screenWidth вказує ширину екрана, відеосно якого ми і малюємо прямокутник
     * @param screenHeight вказує висоут екрана, відносно якого ми і малюєм прямокутник
     */

    public RectanglAdapter(int centerX, int centerY, int width, int height, int screenWidth, int screenHeight) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.width = width;
        this.height = height;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
    }

    /**
     * Метод {@code draw}, що малює наш прямокутник використовуючи чотри лінії
     * Для цього ми претворимо початкову систему малювання відносно центру екрана до системи малювання відносно лівогго нижного кута з інвертованою віссю Х
     */
    @Override
    public void draw() {
        System.out.println("Метод draw() класу RectangleAdapter, який задає загальні значення для прямокутника : " + "center=(" + centerX + "," + centerY + "), width=" + width + ", height=" + height);

        /*
        Обрахування координат
         */
        int left = centerX - width / 2;
        int right = centerX + width / 2;
        int top = centerY - height / 2;
        int bottom = centerY + height / 2;

        /*
         * Пертворення системи координат (з системи відносно центру екрана до системи відносно лівого нижнього кута)
         */
        int xLeftLine = screenWidth - (screenWidth / 2 + left);
        int xRightLine = screenWidth - (screenWidth / 2 + right);
        int yTopLine = screenHeight / 2 + top;
        int yBottomLine = screenHeight / 2 + bottom;

        /*
        Малювання нашого прямокутника
         */
        Line topLine = new Line(xLeftLine, yTopLine, xRightLine, yTopLine);
        Line bottomLine = new Line(xLeftLine, yBottomLine, xRightLine, yBottomLine);
        Line leftLine = new Line(xLeftLine, yTopLine, xLeftLine, yBottomLine);
        Line rightLine = new Line(xRightLine, yTopLine, xRightLine, yBottomLine);

        topLine.draw();
        bottomLine.draw();
        leftLine.draw();
        rightLine.draw();
    }
}
