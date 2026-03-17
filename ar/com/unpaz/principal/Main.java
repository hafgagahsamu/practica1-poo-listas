

package ar.com.unpaz.principal;
import java.util.ArrayList;

import ar.com.unpaz.model.*;



public class Main {
    public static void main(String[] args) {

        ArrayList<Cuenta> cuentas = new ArrayList<>();

        Contacto contacto = new Contacto();
        contacto.setEmail("Samuelzagl@gmail.com");
        contacto.setTelefono(1178104560);


        Cliente cliente = new Cliente();
        cliente.setNombre("Samuel");
        cliente.setApellido("Gonzalez");
        cliente.setDni(23800155);
        cliente.setContacto(contacto);


        Cuenta cuenta = new Cuenta();
        cuenta.setNroCuenta(12239800);
        cuenta.setSaldo(300690);
        cuenta.setCliente(cliente);

        cuentas.add(cuenta);

        for (Cuenta c : cuentas) {
            System.out.println("-----SISTEMA-----");
            System.out.println("Cliente: "+  c.getCliente().getNombre() + " " + c.getCliente().getApellido());
            System.out.println("Numero de Cuenta: " + c.getNroCuenta() + ".- " + "Saldo: "+ c.getSaldo());
            System.out.println("Cliente: " + c.getCliente());
        }


    }

}


