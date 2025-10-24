package Building;

public class BuildingMain {
    public static void main(String[] args) {
        ResidentialBuilding rb = new ResidentialBuilding(
                "p-11 compound", 10, 5000.0, 40, 15000.0);

        CommercialBuilding cb = new CommercialBuilding(
                "p-1 poblacion", 15, 10000.0, 8000.0, 300.0);

        rb.displayInfo();
        cb.displayInfo();
    }
}