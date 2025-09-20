package model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Suscripcion implements Serializable {
	
    public Plan getPlan() {
		return plan;
	}

	public void setPlan(Plan plan) {
		this.plan = plan;
	}

	public LocalDateTime getInicio() {
		return inicio;
	}

	public void setInicio(LocalDateTime inicio) {
		this.inicio = inicio;
	}

	private Plan plan;
    private LocalDateTime inicio;

    public Suscripcion(Plan plan) {
        this.plan = plan;
        this.inicio = LocalDateTime.now();
    }

    public LocalDateTime getVencimiento() {
        return inicio.plusDays(30);
    }

    public String resumen() {
        return plan.resumen() + " | Inicio: " + inicio + " | Vence: " + getVencimiento();
    }
}