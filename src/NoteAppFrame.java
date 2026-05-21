package gui;  // указывает, что класс находится в пакете gui

import model.Note;  // импортирует класс Note
import storage.NoteStorage;  // импортирует класс NoteStorage

import javax.swing.*;  // импортирует все компоненты Swing (кнопки, окна и т.д.)
import java.awt.*;  // импортирует классы для графики и компоновки
import java.awt.event.*;  // импортирует классы для обработки событий

public class NoteAppFrame extends JFrame {  // объявляет класс главного окна, наследующий JFrame
    private NoteStorage storage;  // поле для работы с хранилищем заметок
    private DefaultListModel<String> listModel;  // модель данных для списка (управляет элементами)
    private JList<String> noteList;  // графический компонент для отображения списка
    private JTextField titleField;  // поле для ввода заголовка новой заметки
    private JTextArea contentArea;  // многострочное поле для ввода содержания заметки
    private JLabel statusLabel;  // метка для отображения статуса (сообщений внизу окна)

    public NoteAppFrame() {  // конструктор класса (создаёт и настраивает всё окно)
        storage = new NoteStorage();  // создаёт объект для хранения заметок (загружает сохранённые)
        setTitle("Менеджер заметок");  // устанавливает заголовок окна
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // программа завершается при закрытии окна
        setSize(700, 500);  // задаёт ширину 700 и высоту 500 пикселей
        setLocationRelativeTo(null);  // центрирует окно на экране
        setLayout(new BorderLayout());  // устанавливает менеджер компоновки BorderLayout

        // панель ввода (верхняя часть)
        JPanel inputPanel = new JPanel(new BorderLayout());  // создаёт панель с BorderLayout
        inputPanel.setBorder(BorderFactory.createTitledBorder("Новая заметка"));  // добавляет рамку с заголовком

        titleField = new JTextField();  // создаёт однострочное поле для заголовка
        contentArea = new JTextArea(5, 20);  // создаёт текстовую область: 5 строк, 20 колонок
        contentArea.setLineWrap(true);  // включает перенос слов на новую строку
        JScrollPane scrollContent = new JScrollPane(contentArea);  // добавляет полосы прокрутки к текстовой области

        JPanel titlePanel = new JPanel(new BorderLayout());  // создаёт панель для заголовка (метка + поле)
        titlePanel.add(new JLabel("Заголовок:"), BorderLayout.WEST);  // добавляет метку "Заголовок:" слева
        titlePanel.add(titleField, BorderLayout.CENTER);  // добавляет поле ввода в центр

        inputPanel.add(titlePanel, BorderLayout.NORTH);  // размещает панель заголовка вверху панели ввода
        inputPanel.add(scrollContent, BorderLayout.CENTER);  // размещает текстовую область в центре

        // панель кнопок (справа)
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));  // сетка 3 строки, 1 колонка, отступы 10
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));  // добавляет отступы внутри панели
        JButton addButton = new JButton("➕ Добавить");  // создаёт кнопку "Добавить" с иконкой
        JButton deleteButton = new JButton("🗑 Удалить");  // создаёт кнопку "Удалить"
        JButton saveButton = new JButton("💾 Сохранить в файл");  // создаёт кнопку сохранения
        buttonPanel.add(addButton);  // добавляет первую кнопку на панель
        buttonPanel.add(deleteButton);  // добавляет вторую кнопку
        buttonPanel.add(saveButton);  // добавляет третью кнопку

        // панель списка заметок (левая)
        JPanel listPanel = new JPanel(new BorderLayout());  // создаёт панель для списка
        listPanel.setBorder(BorderFactory.createTitledBorder("Список заметок"));  // добавляет рамку с заголовком
        listModel = new DefaultListModel<>();  // создаёт модель для хранения строк списка
        noteList = new JList<>(listModel);  // создаёт список, используя модель
        noteList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);  // разрешает выбор только одного элемента
        JScrollPane listScroll = new JScrollPane(noteList);  // добавляет прокрутку к списку
        listPanel.add(listScroll, BorderLayout.CENTER);  // размещает список с прокруткой в центре

        // статусная строка (нижняя)
        statusLabel = new JLabel("Готово");  // создаёт метку с текстом "Готово"
        statusLabel.setBorder(BorderFactory.createEtchedBorder());  // добавляет рельефную рамку

        // размещение основных частей в окне
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, listPanel, inputPanel);  // делит окно на левую и правую части с разделителем
        splitPane.setDividerLocation(250);  // устанавливает начальную позицию разделителя (250 пикселей от левого края)
        add(splitPane, BorderLayout.CENTER);  // размещает разделённую панель в центре окна
        add(buttonPanel, BorderLayout.EAST);  // размещает панель кнопок справа
        add(statusLabel, BorderLayout.SOUTH);  // размещает статусную строку внизу

        // обработчики событий для кнопок
        addButton.addActionListener(e -> addNote());  // при нажатии на кнопку "Добавить" вызывается метод addNote
        deleteButton.addActionListener(e -> deleteNote());  // при нажатии на "Удалить" вызывается deleteNote
        saveButton.addActionListener(e -> saveToFile());  // при нажатии на "Сохранить" вызывается saveToFile

        refreshNoteList();  // обновляет отображение списка заметок (загружает существующие)

        addWindowListener(new WindowAdapter() {  // добавляет слушатель событий окна
            @Override  // переопределяет метод
            public void windowClosing(WindowEvent e) {  // вызывается при закрытии окна
                storage.saveToFile();  // автоматически сохраняет все заметки в файл
            }  // конец метода windowClosing
        });  // конец addWindowListener
    }  // конец конструктора NoteAppFrame

    private void addNote() {  // метод для добавления новой заметки
        try {  // блок для перехвата возможных ошибок
            String title = titleField.getText().trim();  // получает текст из поля заголовка и удаляет пробелы по краям
            String content = contentArea.getText().trim();  // получает текст из области содержания и обрезает пробелы

            if (title.isEmpty()) {  // проверяет, пустой ли заголовок
                throw new IllegalArgumentException("Заголовок не может быть пустым");  // выбрасывает исключение с сообщением
            }  // конец проверки заголовка

            Note note = new Note(title, content);  // создаёт новый объект заметки
            storage.addNote(note);  // добавляет заметку в хранилище (список)
            refreshNoteList();  // обновляет отображение списка
            titleField.setText("");  // очищает поле заголовка
            contentArea.setText("");  // очищает текстовую область
            statusLabel.setText("Заметка добавлена");  // обновляет статусную строку
            JOptionPane.showMessageDialog(this, "Заметка успешно добавлена!", "Успех", JOptionPane.INFORMATION_MESSAGE);  // показывает диалоговое окно с информацией
        } catch (IllegalArgumentException ex) {  // перехватывает ошибку некорректного аргумента
            statusLabel.setText("Ошибка: " + ex.getMessage());  // выводит ошибку в статусную строку
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка ввода", JOptionPane.ERROR_MESSAGE);  // показывает диалог с ошибкой
        }  // конец try-catch
    }  // конец метода addNote

    private void deleteNote() {  // метод для удаления выбранной заметки
        int selected = noteList.getSelectedIndex();  // получает индекс выбранного элемента в списке
        if (selected == -1) {  // если ничего не выбрано (индекс = -1)
            JOptionPane.showMessageDialog(this, "Выберите заметку для удаления", "Ошибка", JOptionPane.WARNING_MESSAGE);  // показывает предупреждение
            return;  // выходит из метода
        }  // конец проверки выбора
        int confirm = JOptionPane.showConfirmDialog(this, "Удалить выбранную заметку?", "Подтверждение", JOptionPane.YES_NO_OPTION);  // запрашивает подтверждение (да/нет)
        if (confirm == JOptionPane.YES_OPTION) {  // если пользователь нажал "Да"
            storage.deleteNote(selected);  // удаляет заметку из хранилища по индексу
            refreshNoteList();  // обновляет отображение списка
            statusLabel.setText("Заметка удалена");  // обновляет статусную строку
        }  // конец проверки подтверждения
    }  // конец метода deleteNote

    private void saveToFile() {  // метод для ручного сохранения в файл
        try {  // блок для перехвата ошибок
            storage.saveToFile();  // вызывает метод сохранения в хранилище
            statusLabel.setText("Данные сохранены в notes.dat");  // обновляет статус
            JOptionPane.showMessageDialog(this, "Сохранение выполнено!", "Файл", JOptionPane.INFORMATION_MESSAGE);  // показывает сообщение об успехе
        } catch (Exception e) {  // перехватывает любые исключения
            JOptionPane.showMessageDialog(this, "Ошибка сохранения: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);  // показывает сообщение об ошибке
        }  // конец try-catch
    }  // конец метода saveToFile

    private void refreshNoteList() {  // метод для обновления отображаемого списка заметок
        listModel.clear();  // очищает текущую модель списка (удаляет все элементы)
        for (Note n : storage.getAllNotes()) {  // перебирает все заметки из хранилища
            listModel.addElement(n.toString());  // добавляет строковое представление каждой заметки в модель списка
        }  // конец цикла for
    }  // конец метода refreshNoteList
}  // конец класса NoteAppFrame