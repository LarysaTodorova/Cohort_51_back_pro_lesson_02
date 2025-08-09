package app.code.staff.administration;

import app.code.staff.specialists.productions.MachineOperator;
import app.code.staff.specialists.productions.StoreKeeper;
import org.springframework.beans.factory.annotation.Autowired;

public class ProductionChief {

    @Autowired
    private MachineOperator machineOperator;
    @Autowired
    private StoreKeeper storeKeeper;

    public void giveOrders() {
        machineOperator.work();
        storeKeeper.work();
    }

    public MachineOperator getMachineOperator() {
        return machineOperator;
    }

    public void setMachineOperator(MachineOperator machineOperator) {
        this.machineOperator = machineOperator;
    }

    public StoreKeeper getStoreKeeper() {
        return storeKeeper;
    }

    public void setStoreKeeper(StoreKeeper storeKeeper) {
        this.storeKeeper = storeKeeper;
    }
}
