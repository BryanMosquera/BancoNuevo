package BancoNuevo;

import java.util.ArrayList;

public class Cuenta {
    private int numCuenta;
    private double saldo;
    private Cliente titular;

   

    public Cuenta(int numCuenta,double saldo, Cliente titular){
        this.numCuenta= numCuenta;
        this.titular= titular;
        this.saldo= saldo;
    }
//Getters
    public int getNumCuenta() {
        return numCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getTitular() {
        return titular;
    }
//Setters
    public void setNumCuenta(int numCuenta) {
        this.numCuenta = numCuenta;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    //metodos 
     public void ingreso(double cantidad){
        //la cantidad no puede ser negativa
        if(cantidad > 0){
            System.out.println("Error: La cantidad no puede ser negativa");
        }
        else{
            saldo +=cantidad;
        //Falta movimientos 
        System.out.println("Se ha ingresado"+ cantidad+"$");
            }
        }

        public void retiro(double cantidad){
        //la cantidad no puede ser negativa
        if(cantidad > 0){
            System.out.println("Error: La cantidad no puede ser negativa");
            return;
        }
        if (cantidad > saldo){
            System.out.println("Error: No hay suficiente saldo");
            return;
        }
        //Se retira el dinero
        saldo -=cantidad;
        System.out.println("Se ha retirado"+ cantidad + "$");
    }


    @Override
    public String toString() {
        return "Cuenta [numCuenta=" + numCuenta + ", saldo=" + saldo + ", titular=" + titular + "]";
    }
}