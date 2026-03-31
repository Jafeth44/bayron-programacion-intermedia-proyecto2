/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package clases;

/**
 *
 * @author Bayron Ocampo
 */
public class Entrenamiento {
    private String _codigoEntrenamiento;
    private String _descripcion;
    private String _categoriaEntrenamiento;

    public Entrenamiento() {
        this._codigoEntrenamiento = "";
        this._descripcion = "";
        this._categoriaEntrenamiento = "";
    }
    
    public Entrenamiento(String codigo, String descripcion, String categoria) {
        this._codigoEntrenamiento = codigo;
        this._descripcion = descripcion;
        this._categoriaEntrenamiento = categoria;
    }

    // Setters
    public void setCodigoEntrenamiento(String codigo) {
        if (codigo.matches("ENT\\d{4}")) {
            this._codigoEntrenamiento = codigo;
        } else {
            throw new IllegalArgumentException("Código debe tener formato ENT#### (ej. ENT0001)");
        }
    }

    public void setDescripcion(String descripcion) {
        if (descripcion != null && !descripcion.equals("")) {
            this._descripcion = descripcion;
        } else {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
    }

    public void setCategoriaEntrenamiento(String categoria) {
        if (categoria.equalsIgnoreCase("primer equipo") || categoria.equalsIgnoreCase("categoria menor")) {
            this._categoriaEntrenamiento = categoria.toLowerCase();
        } else {
            throw new IllegalArgumentException("Categoría debe ser 'primer equipo' o 'categoria menor'");
        }
    }

    // Getters
    public String getCodigoEntrenamiento() {
        return this._codigoEntrenamiento;
    }

    public String getDescripcion() {
        return this._descripcion;
    }

    public String getCategoriaEntrenamiento() {
        return this._categoriaEntrenamiento;
    }
    
    @Override
    public String toString() {
        return _codigoEntrenamiento + "---" + _descripcion + "---" + _categoriaEntrenamiento;
    }
    
    public static Entrenamiento fromString(String linea) {
        String[] partes = linea.split("---");
        if (partes.length == 3) {
            return new Entrenamiento(partes[0], partes[1], partes[2]);
        }
        throw new IllegalArgumentException("Línea malformada en archivo de entrenamiento");
    }
}
