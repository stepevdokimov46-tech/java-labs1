package storage;  // указывает, что класс находится в пакете storage

import model.Note;  // импортирует класс Note из пакета model
import java.io.*;  // импортирует все классы для ввода/вывода (файлы, сериализация)
import java.util.ArrayList;  // импортирует коллекцию ArrayList

public class NoteStorage {  // объявляет публичный класс для хранения заметок
    private ArrayList<Note> notes;  // объявляет список заметок как приватное поле
    private static final String FILE_NAME = "notes.dat";  // имя файла для сохранения данных

    public NoteStorage() {  // конструктор класса (без параметров)
        notes = new ArrayList<>();  // инициализирует новый пустой список заметок
        loadFromFile();  // вызывает метод загрузки данных из файла при создании объекта
    }  // конец конструктора

    public void addNote(Note note) {  // метод для добавления заметки в список
        notes.add(note);  // добавляет переданную заметку в конец списка
    }  // конец метода addNote

    public ArrayList<Note> getAllNotes() {  // метод для получения всех заметок
        return new ArrayList<>(notes);  // возвращает копию списка (чтобы нельзя было изменить оригинал)
    }  // конец метода getAllNotes

    public boolean deleteNote(int index) {  // метод для удаления заметки по индексу
        if (index >= 0 && index < notes.size()) {  // проверяет, существует ли элемент с таким индексом
            notes.remove(index);  // удаляет элемент из списка по индексу
            return true;  // возвращает true, если удаление успешно
        }  // конец проверки индекса
        return false;  // возвращает false, если индекс некорректен
    }  // конец метода deleteNote

    public void saveToFile() {  // метод для сохранения списка заметок в файл
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {  // создаёт поток для записи объектов в файл (автозакрытие)
            oos.writeObject(notes);  // записывает весь список заметок в файл
        } catch (IOException e) {  // перехватывает ошибки ввода/вывода
            e.printStackTrace();  // выводит стек ошибки в консоль (для отладки)
        }  // конец try-catch
    }  // конец метода saveToFile

    @SuppressWarnings("unchecked")  // подавляет предупреждение о непроверяемом приведении типов
    public void loadFromFile() {  // метод для загрузки заметок из файла
        File file = new File(FILE_NAME);  // создаёт объект файла с указанным именем
        if (!file.exists()) return;  // если файл не существует, выходит из метода (ничего не загружает)
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {  // создаёт поток для чтения объектов из файла
            notes = (ArrayList<Note>) ois.readObject();  // читает объект из файла и приводит его к ArrayList<Note>
        } catch (IOException | ClassNotFoundException e) {  // перехватывает ошибки ввода/вывода или отсутствия класса
            notes = new ArrayList<>();  // в случае ошибки создаёт новый пустой список
        }  // конец try-catch
    }  // конец метода loadFromFile
}  // конец класса NoteStorage