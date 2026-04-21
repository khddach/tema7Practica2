package entities;

import entities.enumes.EstadoReserva;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Getter
public class Reserva {

    //Atributos
    private static Long contador = 1L;
    private long id;
    private Cliente cliente;
    private LocalDate fecha;
    private LocalTime hora;
    private int numPersonas;
    private double importePrevisto;
    private EstadoReserva estado;
    private String zona;

    public Reserva(Cliente cliente, LocalDate fecha, LocalTime hora, int numPersonas, double importePrevisto, EstadoReserva estado, String zona) {
        this.id = contador++;
        this.cliente = cliente;
        this.fecha = fecha;
        this.hora = hora;
        this.numPersonas = numPersonas;
        this.importePrevisto = importePrevisto;
        this.estado = estado;
        this.zona = zona;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public void setNumPersonas(int numPersonas) {
        this.numPersonas = numPersonas;
    }

    public void setImportePrevisto(double importePrevisto) {
        this.importePrevisto = importePrevisto;
    }

    public void setEstado(EstadoReserva estado) {
        this.estado = estado;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }


    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Reserva{");
        sb.append("ID: ").append(id);
        sb.append(" | ").append(cliente.getDni());
        sb.append(" | ").append(fecha);
        sb.append(" ").append(hora.format(DateTimeFormatter.ofPattern("hh:mm")));
        sb.append(" | ").append(numPersonas).append(" pers");
        sb.append(" | ").append(importePrevisto).append("€");
        sb.append(" | ").append(estado);
        sb.append(" | ").append(zona).append('\'');
        return sb.toString();
    }
}
