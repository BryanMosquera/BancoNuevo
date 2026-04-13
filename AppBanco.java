package BancoNuevo;

import java.time.LocalDate;

public class AppBanco {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("12345678A", "Juan", "Pérez", "Calle Falsa 123", LocalDate.of(1990, 1, 1), "Madrid");
        System.out.println(c1.nombreCompleto());
        System.out.println(c1.direccionCompleta());
        Cuenta cuenta1 = new Cuenta(12345, 0.0, c1);
        System.out.println(cuenta1.getNumCuenta());
        System.out.println(cuenta1);
        cuenta1.ingreso(1000);
        cuenta1.retiro(200);
        System.out.println("Fin de la clase");

    
    }
}

