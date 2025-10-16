package work3.task2;

/**
 *Клас Demonstrator (якйи виконує роль Client)
 *Створює об'єкт RectanglAdapter та викликає метод draw
 */
public class Demonstrator {
    public static void main(String[] args) {
        int demoWidth = 1000;
        int demoHeight = 800;
        /*
        Створення прямокутник за допомогою адаптера
         */
        Shape rectangle = new RectanglAdapter (0, 0, 200, 100, demoWidth, demoHeight);
        rectangle.draw();
    }
}