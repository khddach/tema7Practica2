package app;

import entities.Cliente;
import entities.Reserva;
import entities.Restaurante;
import entities.enumes.EstadoReserva;
import servicios.RestauranteService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.IntSummaryStatistics;

public class Main {

    private static Restaurante restaurante;

    private static void initRestaurante() {
        restaurante = new Restaurante("RestauranteLuna");

        Cliente cliente1 = new Cliente("T11111","Alex","111444777","alex@gmail.com","Vera");
        Cliente cliente2 = new Cliente("T22222","Dani","111444777","Dani@gmail.com","Vera");
        Cliente cliente3 = new Cliente("T33333","Mohamed","111444777","Mohamed@gmail.com","Cuevas del almazora");
        Cliente cliente4 = new Cliente("T44444","Anass","111444777","Anass@gmail.com","Cuevas del almazora");
        Cliente cliente5 = new Cliente("T55555","Messi","111444777","Messi@gmail.com","Garrucha");
        Cliente cliente6 = new Cliente("T66666","Steven","111444777","Steven@gmail.com","Garrucha");
        Cliente cliente7 = new Cliente("T77777","Timo","111444777","Timo@gmail.com","Antas");
        Cliente cliente8 = new Cliente("T88888","Marie","111444777","Marie@gmail.com","Antas");

        restaurante.addCliente(cliente1);
        restaurante.addCliente(cliente2);
        restaurante.addCliente(cliente3);
        restaurante.addCliente(cliente4);
        restaurante.addCliente(cliente5);
        restaurante.addCliente(cliente6);
        restaurante.addCliente(cliente7);
        restaurante.addCliente(cliente8);



        for (int i = 1; i <= 15; i++) {

            int randomNumberDate = (int) (Math.random() * 3);
            int randomNumberTime = (int) (Math.random() * 20) + 1;
            int randomNumberZona = (int) (Math.random() * 4) + 1;
            int randomEstadoReserva = (int) (Math.random() * 4) + 1;
            int randomCliente = (int) (Math.random() * 8);
            int randomNumberPerson = (int) (Math.random() * 10) + 1;
            double randomImportePrevisto = (Math.random() * 210.99) + 1.0;

            EstadoReserva estadoReserva = switch (randomEstadoReserva) {
                case 1 -> EstadoReserva.ATENDIDA;
                case 2 -> EstadoReserva.CANCELADA;
                case 3 -> EstadoReserva.CONFIRMADA;
                case 4 -> EstadoReserva.PENDIENTE;
                default -> EstadoReserva.ATENDIDA;
            };


            Reserva reserva = new Reserva(restaurante.getClientes().get(randomCliente),
                    LocalDate.now().plusDays(randomNumberDate),
                    LocalTime.now().plusHours(randomNumberTime),
                    randomNumberPerson,
                    randomImportePrevisto,
                    estadoReserva,
                    "mesa" + randomNumberZona);

            restaurante.addReserva(reserva);

        }
    }

    public static void main(String[] args) {

        //init
        initRestaurante();

        RestauranteService restauranteService = new RestauranteService(restaurante);


        IO.println("*****************************************************");
        //1.Reservas confirmadas de una fecha concreta
        restauranteService.getReservasConfirmadas(LocalDate.now()).forEach(IO::println);


        IO.println("*****************************************************");
        //2. Reservas de más de X personas
        restauranteService.getReservasGrandes(2).forEach(IO::println);


        IO.println("*****************************************************");
        //3. Primera reserva cancelada
        restauranteService.getPrimeraCancelada().ifPresent(IO::println);


        IO.println("*****************************************************");
        //4. Reservas ordenadas por número de personas
        restauranteService.getReservasOrdenadas(LocalDate.now()).forEach(IO::println);


        IO.println("*****************************************************");
        //5. Clientes con reservas grandes
        restauranteService.getClientesReservasGrandes().forEach(IO::println);


        IO.println("*****************************************************");
        //6. Total previsto de reservas atendidas
        IO.println(" Total previsto de reservas atendidas --> " + restauranteService.getTotalPrevistoAtendidas());



        IO.println("*****************************************************");
        //7. Número de reservas por estado
        restauranteService.getReservasPorEstado()
                .forEach((estadoReserva, numeros) ->  IO.println(estadoReserva.toString() + " --> " + numeros));



        IO.println("*****************************************************");
        //8. Número de reservas por zona
        restauranteService.getReservasPorZona()
                .forEach((zona, numeros) ->  IO.println(zona + " --> " + numeros));



        IO.println("*****************************************************");
        //9. Reservas agrupadas por fecha
        restauranteService.getReservasAgrupadasPorFecha()
                .forEach((fecha, reservas) -> {
                    IO.println(fecha + " --> ");
                    reservas.forEach(IO::println);
                });



        IO.println("*****************************************************");
        //10. Cliente con más reservas
        restauranteService.getClienteTop()
                .ifPresent(entry -> IO.println(entry.getKey()));



        IO.println("*****************************************************");
        //11. Recaudación prevista por fecha
        restauranteService.getTotalPrevistoAgrupadoPorFecha()
                .forEach((fecha, numeros) ->  IO.println(fecha + " --> " + numeros));



        IO.println("*****************************************************");
        //12. Estadísticas de comensales
        IntSummaryStatistics getPacienteEstadisticasTodo = restauranteService.getEstadisticasNumPersonas();
        IO.println(" Media " + getPacienteEstadisticasTodo.getAverage());
        IO.println(" mínima " + getPacienteEstadisticasTodo.getMin());
        IO.println(" máxima " + getPacienteEstadisticasTodo.getMax());
        IO.println(" suma " + getPacienteEstadisticasTodo.getSum());



        IO.println("*****************************************************");
        //13. Clientes ordenados alfabéticamente
        restauranteService.getClientes()
                .forEach(IO::println);



        IO.println("*****************************************************");
        //14. Reservas futuras
        restauranteService.getReservasFuturasAgrupadasPorFecha()
                .forEach((fecha, reservas) -> {
                    IO.println(fecha + " --> ");
                    reservas.forEach(IO::println);
                });



        IO.println("*****************************************************");
        //15. Porcentaje de reservas canceladas
        IO.println("Porcentaje de reservas canceladas: --> " + restauranteService.getPorcentajeCanceladas());

    }
}
