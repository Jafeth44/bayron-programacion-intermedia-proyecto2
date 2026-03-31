/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package clases;

import java.time.LocalDateTime;

/**
 *
 * @author Bayron Ocampo
 */
public class PrimerEquipo extends Deportista {
    private double _peso;
    private double _porcentajeGrasa;

    public PrimerEquipo() {
        super();
        this.setCategoria("primer equipo");
        this._peso = 0.0;
        this._porcentajeGrasa = 0.0;
    }

    // Setters
    public void setPeso(double peso) {
        if (peso > 0) {
            this._peso = peso;
        } else {
            throw new IllegalArgumentException("Formato incorrecto: el peso debe ser un número positivo.");
        }
    }

    public void setPorcentajeGrasa(double grasa) {
        if (grasa >= 0 && grasa <= 100) {
            this._porcentajeGrasa = grasa;
        } else {
            throw new IllegalArgumentException("Formato incorrecto: el porcentaje de grasa debe estar entre 0 y 100.");
        }
    }

    // Getters
    public double getPeso() {
        return _peso;
    }

    public double getPorcentajeGrasa() {
        return _porcentajeGrasa;
    }
    
    @Override
    public String toString() {
        return super.toString() + "---" + _peso + "---" + _porcentajeGrasa;
    }

    
    public static PrimerEquipo fromString(String linea) {
        String[] partes = linea.split("---");
        if (partes.length < 7) {
            throw new IllegalArgumentException("Datos incompletos en línea para PrimerEquipo.");
        }

        PrimerEquipo primerEquipo = new PrimerEquipo();
        primerEquipo.setCategoria(partes[0]);
        primerEquipo.setNombreJugador(partes[1]);
        primerEquipo.setNumero(Integer.parseInt(partes[2]));
        primerEquipo.setPosicion(partes[3]);
        primerEquipo.setEstatura(Integer.parseInt(partes[4]));
        primerEquipo.setTipoEntrenamiento(partes[5]);
        primerEquipo.setFecha(LocalDateTime.parse(partes[6]));
        primerEquipo.setPeso(Double.parseDouble(partes[7]));
        primerEquipo.setPorcentajeGrasa(Double.parseDouble(partes[8]));
        return primerEquipo;
    }
}