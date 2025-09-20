package model;

public class PlanPremium extends Plan {
    public PlanPremium() {
        super("Premium", 4, "4K");
    }

    @Override
    public double calcularPrecio() {
        return 49.99;
    }
}