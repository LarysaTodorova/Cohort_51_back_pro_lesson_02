package app.code;

import app.code.staff.administration.Director;
import app.code.staff.administration.ProductionChief;
import app.code.staff.administration.SalesChief;
import app.code.staff.specialists.Secretary;
import app.code.staff.specialists.productions.MachineOperator;
import app.code.staff.specialists.productions.StoreKeeper;
import app.code.staff.specialists.sales.Merchandiser;
import app.code.staff.specialists.sales.SalesManager;

public class Application {

    public static void main(String[] args) {

        MachineOperator machineOperator = new MachineOperator();
        StoreKeeper storeKeeper = new StoreKeeper();

        Merchandiser merchandiser = new Merchandiser();
        SalesManager salesManager = new SalesManager();
        Secretary secretary = new Secretary();

        ProductionChief productionChief = new ProductionChief();
        productionChief.setMachineOperator(machineOperator);
        productionChief.setStoreKeeper(storeKeeper);

        SalesChief salesChief = new SalesChief();
        salesChief.setSalesManager(salesManager);
        salesChief.setMerchandiser(merchandiser);

        Director director = new Director();
        director.setProductionChief(productionChief);
        director.setSalesChief(salesChief);
        director.setSecretary(secretary);

        director.manageCompany();

    }
}
