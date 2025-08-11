package app.homework_02;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class BookAppWithSpring {
    public static void main(String[] args) {


        AbstractApplicationContext context =
                new AnnotationConfigApplicationContext("app.homework_02.config");

        Book book = context.getBean(Book.class);

        book.write();
    }
}
