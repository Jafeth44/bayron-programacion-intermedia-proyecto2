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
public class Deportista {
    private LocalDateTime _fecha;
    private String _nombreJugador;
    private int _numero;
    private String _posicion;
    private int _estatura;
    private String _tipoEntrenamiento;
    private String _categoria;

    // default constructor
    public Deportista() {
        this._fecha = LocalDateTime.now();
        this._nombreJugador = "";
        this._numero = 0;
        this._posicion = "";
        this._estatura = 0;
        this._tipoEntrenamiento = "";
        this._categoria = "";
    }

    public Deportista(
        String categoria,
        String nombre,
        int numero,
        String posicion, 
        int estatura,
        String entrenamiento,
        String fecha

    ) {
        this._categoria = categoria;
        this._nombreJugador = nombre;
        this._numero = numero;
        this._posicion = posicion;
        this._estatura = estatura;
        this._tipoEntrenamiento = entrenamiento;
        this._fecha = LocalDateTime.parse(fecha);
    }

    // setters
    public void setNombreJugador(String nombre) {
        if (nombre.length() >= 5 && nombre.length() <= 15) {
            this._nombreJugador = nombre;
        } else {
            throw new IllegalArgumentException("Formato incorrecto: el nombre debe tener entre 5 y 15 caracteres.");
        }
    }

    public void setNumero(int numero) {
        if (numero >= 0 && numero <= 99) {
            this._numero = numero;
        } else {
            throw new IllegalArgumentException("Formato incorrecto: el número debe estar entre 0 y 99.");
        }
    }

    public void setPosicion(String posicion) {
        if (posicion.equals("DEL")
                || posicion.equals("DEF")
                || posicion.equals("POR")
                || posicion.equals("MED")) {
            this._posicion = posicion;
        } else {
            throw new IllegalArgumentException("Valor incorrecto: las posiciones válidas son DEL, DEF, POR y MED.");
        }
    }

    public void setEstatura(int estatura) {
        if (estatura > 1 && estatura < 300) {
            this._estatura = estatura;
        } else {
            throw new IllegalArgumentException("Formato incorrecto: la estatura debe ser mayor a 1 y menor que 300 cm.");
        }
    }

    public void setTipoEntrenamiento(String tipoEntrenamiento) {
        if (tipoEntrenamiento != null && !tipoEntrenamiento.trim().isEmpty()) {
            this._tipoEntrenamiento = tipoEntrenamiento;
        } else {
            throw new IllegalArgumentException("El tipo de entrenamiento no puede estar vacío.");
        }
    }

    public void setCategoria(String categoria) {
        if (categoria.equals("primer equipo") || categoria.equals("categoria menor")) {
            this._categoria = categoria;
        } else {
            throw new IllegalArgumentException("Valor incorrecto: las categorias válidas son primer equipo o categoria menor");
        }
    }
    
    public void setFecha(LocalDateTime fecha) {
        this._fecha = fecha;
    }

    // getters
    public String getNombreJugador() {
        return _nombreJugador;
    }

    public int getNumero() {
        return _numero;
    }

    public String getPosicion() {
        return _posicion;
    }

    public int getEstatura() {
        return _estatura;
    }

    public LocalDateTime getFecha() {
        return _fecha;
    }

    public String getTipoEntrenamiento() {
        return _tipoEntrenamiento;
    }

    public String getCategoria() {
        return _categoria;
    }

    @Override
    public String toString() {
        return 
            _categoria + "---" + 
            _nombreJugador + "---" +
            _numero + "---" +
            _posicion + "---" +
            _estatura + "---" +
            _tipoEntrenamiento + "---" +
            _fecha;
    }

    public static Deportista fromString(String linea) {
        String[] partes = linea.split("---");
        if (partes.length == 7) {
            return new Deportista(
                partes[0],
                partes[1],
                Integer.parseInt(partes[2]),
                partes[3],
                Integer.parseInt(partes[4]),
                partes[5],
                partes[6]
            );
        }
        throw new IllegalArgumentException("Línea malformada en archivo de jugadores");
    }
}
