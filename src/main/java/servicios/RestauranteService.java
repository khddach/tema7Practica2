package servicios;


import entities.Cliente;
import entities.Reserva;
import entities.Restaurante;
import entities.enumes.EstadoReserva;


import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;



public class RestauranteService {
    private Restaurante restaurante;

    public RestauranteService(Restaurante restaurante) {
        this.restaurante = restaurante;
    }


    /**
     *
     * mostrar todas las reservas con estado
     * CONFIRMADA
     * de una fecha dada, ordenadas por hora de forma ascendente
     * @param fecha
     * @return  List<Reserva>
     */
    public List<Reserva> getReservasConfirmadas(LocalDate fecha) {

        return this.restaurante.getReservas()
                .stream()
                .filter(reserva -> reserva.getEstado().equals(EstadoReserva.CONFIRMADA))
                .filter(reserva -> reserva.getFecha().equals(fecha))
                .sorted(Comparator.comparing(Reserva::getHora))
                .toList();

    }



    /**
     * mostrar las reservas que tengan más de un número
     * @param numPersonas
     * @return  List<Reserva>
     */
    public List<Reserva> getReservasGrandes(int numPersonas) {

        return this.restaurante.getReservas()
                .stream()
                .filter(reserva -> reserva.getNumPersonas() >= numPersonas)
                .toList();

    }



    /**
     * buscar la primera reserva cancelada de la lista.
     * @return  Optional<Reserva>
     */
    public Optional<Reserva> getPrimeraCancelada() {

        return this.restaurante.getReservas()
                .stream()
                .filter(reserva -> reserva.getEstado().equals(EstadoReserva.CANCELADA))
                .findFirst();

    }


    /**
     *  mostrar todas las reservas no canceladas ordenadas
     * de mayor a menor número de personas en una fecha determinada.
     * @param fecha
     * @return List<Reserva>
     */
    public List<Reserva> getReservasOrdenadas(LocalDate fecha) {

        return this.restaurante.getReservas()
                .stream()
                .filter(reserva -> reserva.getFecha().equals(fecha))
                .filter(reserva -> !reserva.getEstado().equals(EstadoReserva.CANCELADA))
                .sorted(Comparator.comparing(Reserva::getNumPersonas).reversed())
                .toList();

    }


    /**
     *  obtener los nombres de los clientes que tengan alguna reserva
     * de más de 6 personas
     * @return List<String>
     */
    public List<String> getClientesReservasGrandes() {

        return this.restaurante.getReservas()
                .stream()
                .filter(reserva -> reserva.getNumPersonas() > 6 )
                .map(Reserva::getCliente)
                .map(Cliente::getNombre)
                .toList();

    }


    /**
     *   calcular la suma total de importePrevisto de todas las reservas con estado ATENDIDA
     * @return double
     */
    public double getTotalPrevistoAtendidas() {

        return this.restaurante.getReservas()
                .stream()
                .filter(reserva -> reserva.getEstado().equals(EstadoReserva.ATENDIDA) )
                .mapToDouble(Reserva::getImportePrevisto)
                .sum();

    }


    /**
     * crear un mapa donde la clave sea el estado de la reserva y el valor sea
     * el número total de reservas de ese estado
     *
     * @return Map<EstadoReserva, Long>
     */
    public Map<EstadoReserva, Long> getReservasPorEstado() {

        return this.restaurante.getReservas()
                .stream()
                .collect(Collectors.groupingBy(Reserva::getEstado,Collectors.counting()));

    }


    /**
     * crear un mapa donde la clave sea la zona (
     * terraza ,
     * y el valor sea el número de reservas de esa zona
     *
     * @return Map<String, Long>
     */
    public Map<String, Long> getReservasPorZona() {

        return this.restaurante.getReservas()
                .stream()
                .collect(Collectors.groupingBy(Reserva::getZona,Collectors.counting()));

    }


    /**
     * crear un mapa donde la clave sea la fecha y el valor sea la
     * lista de reservas de ese día
     *
     * @return Map<LocalDate, List<Reserva>>
     */
    public Map<LocalDate, List<Reserva>> getReservasAgrupadasPorFecha() {

        return this.restaurante.getReservas()
                .stream()
                .collect(Collectors.groupingBy(Reserva::getFecha));

    }



    /**
     * Obtener el cliente que más reservas tiene en el restaurante
     *
     * @return Map<String, Long>
     */
    public Optional<Map.Entry<Cliente, Long>> getClienteTop() {

        return this.restaurante.getReservas()
                .stream()
                .collect(Collectors.groupingBy(Reserva::getCliente,Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());

    }



    /**
     * mostrar la suma del importe previsto de las reservas
     * agrupada por fecha
     *
     * @return Map<LocalDate, Double>
     */
    public Map<LocalDate, Double> getTotalPrevistoAgrupadoPorFecha() {

        return this.restaurante.getReservas()
                .stream()
                .collect(Collectors.groupingBy(Reserva::getFecha,Collectors.summingDouble(Reserva::getImportePrevisto)));

    }


    /**
     *obtener estadísticas sobre el número de personas por reserva:
     * @return IntSummaryStatistics
     */
    public IntSummaryStatistics getEstadisticasNumPersonas() {

        return this.restaurante.getReservas()
                .stream()
                .mapToInt(Reserva::getNumPersonas)
                .summaryStatistics();

    }


    /**
     *mostrar la lista de clientes ordenada por nombre
     * @return List<Cliente>
     */
    public List<Cliente> getClientes() {

        return this.restaurante.getReservas()
                .stream()
                .map(Reserva::getCliente)
                .distinct()
                .sorted(Comparator.comparing(Cliente::getNombre))
                .toList();

    }



    /**
     * crear un mapa donde la clave sea la fecha y el valor
     * sea la lista de reservas de ese día, para las reservas a partir de hoy. Las reservas deben estar
     * previamente ordenadas por fecha
     *
     * @return Map<LocalDate, List<Reserva>>
     */
    public Map<LocalDate, List<Reserva>> getReservasFuturasAgrupadasPorFecha() {

        return this.restaurante.getReservas()
                .stream()
                .sorted(Comparator.comparing(Reserva::getFecha))
                .filter(reserva -> reserva.getFecha().isAfter(LocalDate.now()))
                .collect(Collectors.groupingBy(Reserva::getFecha));

    }




    /**
     * calcular qué porcentaje del total de reservas están canceladas
     *
     * @return Map<LocalDate, List<Reserva>>
     */
    public double getPorcentajeCanceladas() {


        long CanceladasCount = this.restaurante.getReservas().stream()
                .filter(reserva -> reserva.getEstado().equals(EstadoReserva.CANCELADA))
                .count();

        if (this.restaurante.getReservas().size() != 0) {

            return CanceladasCount  * 100.0  / this.restaurante.getReservas().size();

        } else {

            return 0;

        }

    }


}
