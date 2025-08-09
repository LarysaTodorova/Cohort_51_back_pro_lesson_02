package app.code;

import app.code.staff.administration.Director;
import app.code.staff.administration.ProductionChief;
import app.code.staff.administration.SalesChief;
import app.code.staff.specialists.Secretary;
import app.code.staff.specialists.productions.MachineOperator;
import app.code.staff.specialists.productions.StoreKeeper;
import app.code.staff.specialists.sales.Merchandiser;
import app.code.staff.specialists.sales.SalesManager;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class ApplicationWithSpring {

    public static void main(String[] args) {

        // Получаем контекст приложения ( хранилище бинов )
        AbstractApplicationContext context =
                new AnnotationConfigApplicationContext("app.config");

        //  Из контекста получаем Bean директора
        Director director = context.getBean(Director.class);

        director.manageCompany();

    }
}
