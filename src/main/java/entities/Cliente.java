package entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;


@AllArgsConstructor
@Data
public class Cliente {
    //Atributos
    private String dni;
    private String nombre;
    private String telefono;
    private String email;
    private String ciudad;

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("");
        sb.append("DNI: ").append(dni);
        sb.append(" | Nombre: ").append(nombre);
        sb.append(" | ").append(telefono);
        sb.append(" | ").append(email);
        sb.append(" | ").append(ciudad);
        return sb.toString();
    }
}
