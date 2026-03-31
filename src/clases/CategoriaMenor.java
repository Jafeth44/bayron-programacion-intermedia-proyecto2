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
public class CategoriaMenor extends Deportista {
    private String _descripcionCategoria;

    public CategoriaMenor() {
        super();
        this.setCategoria("categoria menor");
        this._descripcionCategoria = "";
    }

    // Setters
    public void setDescripcionCategoria(String categoria) {
        if (categoria.equals("U15")
        || categoria.equals("U17")
        || categoria.equals("U21")) {
            this._descripcionCategoria = categoria;
        } else {
            throw new IllegalArgumentException("Valor incorrecto: las categorias válidas son U15, U17 y U21.");
        }
    }
    
    // Getters
    public String getDescripcionCategoria() {
        return this._descripcionCategoria;
    }

    @Override
    public String toString() {
        return super.toString() + "---" + _descripcionCategoria;
    }

public static CategoriaMenor fromString(String linea) {
    String[] partes = linea.split("---");
    if (partes.length < 7) {
        throw new IllegalArgumentException("Datos incompletos en línea para CategoriaMenor.");
    }
    
    CategoriaMenor categoriaMenor = new CategoriaMenor();
    categoriaMenor.setCategoria(partes[0]); // Asegúrate de que se esté asignando correctamente
    categoriaMenor.setNombreJugador(partes[1]);
    categoriaMenor.setNumero(Integer.parseInt(partes[2]));
    categoriaMenor.setPosicion(partes[3]);
    categoriaMenor.setEstatura(Integer.parseInt(partes[4]));
    categoriaMenor.setTipoEntrenamiento(partes[5]);
    categoriaMenor.setFecha(LocalDateTime.parse(partes[6]));  // Asegúrate de que el formato de fecha sea correcto
    categoriaMenor.setDescripcionCategoria(partes[7]);
    return categoriaMenor;
}
}
