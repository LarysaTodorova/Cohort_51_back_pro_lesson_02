package app.homework_02.config;

import app.homework_02.Author;
import app.homework_02.Book;
import app.homework_02.Genre;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Author getAuthor() {
        return new Author();
    }

    @Bean
    public Genre getGenre() {
        return new Genre();
    }

    @Bean
    public Book getBook() {
        return new Book();
    }
}
