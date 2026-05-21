import gui.NoteAppFrame;  // импортирует класс главного окна из пакета gui
import javax.swing.SwingUtilities;  // импортирует утилитарный класс для работы с потоками Swing

public class Main {  // объявляет публичный класс Main
    public static void main(String[] args) {  // главный метод, с которого начинается программа
        SwingUtilities.invokeLater(() -> {  // запускает код в потоке обработки событий Swing (для безопасности)
            NoteAppFrame app = new NoteAppFrame();  // создаёт объект главного окна приложения
            app.setVisible(true);  // делает окно видимым для пользователя
        });  // конец invokeLater
    }  // конец метода main
}  // конец класса Main