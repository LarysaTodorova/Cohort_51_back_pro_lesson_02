package app.homework_02;

public class BookApp {

    public static void main(String[] args) {


        Genre genre = new Genre();
        Author author = new Author();
        Book book = new Book();

        book.setGenre(genre);
        book.setAuthor(author);

        book.write();
    }
}
