public class Main {
    public static void main(String[] args) {

        // Создание объектов Author
        Author author1 = new Author("Лев", "Толстой");
        Author author2 = new Author("Федор", "Достоевский");

        // Создание объектов Book (инициализация с обязательным Author)
        Book book1 = new Book("Война и мир", author1, 1869);
        Book book2 = new Book("Преступление и наказание", author2, 1866);

        // Вывод начальной информации (используем геттеры)
        System.out.println("--- Библиотечный справочник: Начальные данные ---");

        System.out.println("Книга 1: " + book1.getTitle());
        System.out.println("Автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName());
        System.out.println("Год публикации: " + book1.getPublicationYear());

        System.out.println("--------------------------------------------------");

        System.out.println("Книга 2: " + book2.getTitle());
        System.out.println("Автор: " + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getLastName());
        System.out.println("Год публикации: " + book2.getPublicationYear());

        System.out.println("--------------------------------------------------");

        // Изменение года публикации одной из книг с помощью сеттера
        book1.setPublicationYear(1867);

        // Вывод измененной информации
        System.out.println("--- Изменение года публикации ---");
        System.out.println("Книга 1: " + book1.getTitle());
        System.out.println("Новый год публикации: " + book1.getPublicationYear());
    }
}