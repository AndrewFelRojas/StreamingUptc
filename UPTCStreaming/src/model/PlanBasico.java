package model;

public class PlanBasico extends Plan {
    public PlanBasico() {
        super("Básico", 1, "SD");
    }

    @Override
    public double calcularPrecio() {
        return 19.99;
    }
}