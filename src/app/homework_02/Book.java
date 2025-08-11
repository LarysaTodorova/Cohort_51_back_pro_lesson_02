package app.homework_02;

import org.springframework.beans.factory.annotation.Autowired;

public class Book {

    @Autowired
  private Author author;
    @Autowired
  private Genre genre;

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void write() {
        genre.write();
        author.write();
    }
}
