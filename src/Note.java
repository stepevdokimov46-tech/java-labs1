package model;  // указывает, что класс находится в пакете model

import java.io.Serializable;  // импортирует интерфейс для возможности сохранения в файл
import java.time.LocalDateTime;  // импортирует класс для работы с датой и временем
import java.time.format.DateTimeFormatter;  // импортирует класс для форматирования даты

public class Note implements Serializable {  // объявляет публичный класс Note, реализующий сериализацию
    private static final long serialVersionUID = 1L;  // уникальный идентификатор версии для сериализации
    private String title;  // поле для хранения заголовка заметки
    private String content;  // поле для хранения содержимого заметки
    private LocalDateTime createdAt;  // поле для хранения даты и времени создания

    public Note(String title, String content) {  // конструктор класса, принимает заголовок и содержание
        if (title == null || title.trim().isEmpty()) {  // проверяет, пустой ли заголовок или состоит из пробелов
            throw new IllegalArgumentException("Заголовок не может быть пустым");  // выбрасывает исключение с сообщением
        }  // конец условия проверки заголовка
        this.title = title;  // сохраняет переданный заголовок в поле объекта
        this.content = content;  // сохраняет переданное содержание в поле объекта
        this.createdAt = LocalDateTime.now();  // записывает текущую дату и время в поле createdAt
    }  // конец конструктора

    public String getTitle() { return title; }  // возвращает значение поля title
    public void setTitle(String title) { this.title = title; }  // устанавливает новое значение для title
    public String getContent() { return content; }  // возвращает значение поля content
    public void setContent(String content) { this.content = content; }  // устанавливает новое значение для content
    public LocalDateTime getCreatedAt() { return createdAt; }  // возвращает дату и время создания

    @Override  // указывает, что метод переопределяет метод родительского класса
    public String toString() {  // переопределяет метод преобразования объекта в строку
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");  // создаёт формат даты: день.месяц.год часы:минуты
        return title + " (" + createdAt.format(formatter) + ")";  // возвращает строку вида "Заголовок (01.01.2023 12:00)"
    }  // конец метода toString
}  // конец класса Note