package entities;

import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@ToString
public class Restaurante {

    //Atributos
    private String nombre;
    private List<Cliente> clientes;
    private List<Reserva> reservas;


    public Restaurante(String nombre) {

        this.nombre = nombre;
        this.clientes = new ArrayList<>();
        this.reservas = new ArrayList<>();

    }


    public void  addCliente(Cliente c) {
        this.clientes.add(c);
    }

    public void  addReserva(Reserva r) {
        this.reservas.add(r);
    }

    public Cliente getClientePorDni(String dni) {

        Cliente cliente = null;

        for (Cliente clienteDni : clientes) {

            if (clienteDni.getDni().equals(dni)) {
                cliente = clienteDni;
                break;
            }
        }

        return cliente;
    }

}
