import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

public class Library {
    public static void main(String[] args) {
        ArrayList<Book> library = new ArrayList<>();
        library.add(new Book("Мастер и Маргарита", "Булгаков"));
        library.add(new Book("Собачье сердце", "Булгаков"));
        library.add(new Book("Война и мир", "Толстой"));
        library.add(new Book("Преступление и наказание", "Достоевский"));

        Scanner sc = new Scanner(System.in);
        System.out.print("Введите имя автора для поиска: ");
        String searchAuthor = sc.nextLine();

        System.out.println("Книги автора " + searchAuthor + ":");
        boolean found = false;
        for (Book b : library) {
            if (b.author.equalsIgnoreCase(searchAuthor)) {
                System.out.println("- " + b.title);
                found = true;
            }
        }

        if (!found) System.out.println("Книг этого автора не найдено.");
    }
}
