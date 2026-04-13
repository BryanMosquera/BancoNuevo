package BancoNuevo;

import java.time.LocalDate;

public class Movimiento {
    private LocalDate fechaHora;
    private double importe;
    private double saldofinal;
    private String tipo;

    public Movimiento(LocalDate fechaHora, double importe, double saldofinal, String tipo) {
        this.fechaHora = fechaHora;
        this.importe = importe;
        this.saldofinal = saldofinal;
        this.tipo = tipo;
    }

    @Override
    public String toString(){
        return "Movimiento" + "Fecha y hora"+ fechaHora + "Importe"+ importe + "Saldo final"+ saldofinal + "Tipo"+ tipo;
    }
}

