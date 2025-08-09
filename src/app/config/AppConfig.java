package app.config;

import app.code.staff.administration.Director;
import app.code.staff.administration.ProductionChief;
import app.code.staff.administration.SalesChief;
import app.code.staff.specialists.Secretary;
import app.code.staff.specialists.productions.MachineOperator;
import app.code.staff.specialists.productions.StoreKeeper;
import app.code.staff.specialists.sales.Merchandiser;
import app.code.staff.specialists.sales.SalesManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Director getDirector() {
        return new Director();
    }

    @Bean
    public ProductionChief getProductionChief() {
        return new ProductionChief();
    }

    @Bean
    public SalesChief getSalesChief() {
        return new SalesChief();
    }

    @Bean
    public MachineOperator getMachineOperator() {
        return new MachineOperator();
    }

    @Bean
    public StoreKeeper getStoreKeeper() {
        return new StoreKeeper();
    }

    @Bean
    public Merchandiser getMerchandiser() {
        return new Merchandiser();
    }

    @Bean
    public SalesManager getSalesManager() {
        return new SalesManager();
    }

    @Bean
    public Secretary getSecretary() {
        return new Secretary();
    }

}
