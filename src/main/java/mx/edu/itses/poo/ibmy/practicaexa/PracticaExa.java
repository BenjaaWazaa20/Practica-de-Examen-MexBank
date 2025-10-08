package mx.edu.itses.poo.ibmy.practicaexa;
import Clases.CuentaAhorro;
import Clases.TarjetaCredito;
import Clases.TarjetaDebito;
public class PracticaExa {

    public static void main(String[] args) {
        TarjetaCredito t = new TarjetaCredito(500, 2000, "Benja", 1234);
        t.apertura();
        System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::");
        t.depositar(2000);
        System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::");
        t.sumarinteres();
        System.out.println("________________________________________________");
        TarjetaDebito td = new TarjetaDebito(15000,"Benja", 1235);
        td.apertura();
        System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::");
        td.depositar(3900);
        System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::");
        td.retirar(1384);
        System.out.println("________________________________________________");
        CuentaAhorro c = new CuentaAhorro(3500,"Benja", 1235);
        c.apertura();
        System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::");
        c.depositar(2000);
        System.out.println("::::::::::::::::::::::::::::::::::::::::::::::::");
        c.invertir();
        System.out.println("________________________________________________");
    }
}
