/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistencia;

import clases.Entrenamiento;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author Bayron Ocampo
 */
public class RegistrarEntrenamientos {
    private static RegistrarEntrenamientos _instancia;
    private final ArrayList<Entrenamiento> _entrenamientos;
    
    private RegistrarEntrenamientos() {
        _entrenamientos = new ArrayList<>();
        cargar();
    }
    
    public static RegistrarEntrenamientos getInstancia() {
        if (_instancia == null) {
            _instancia = new RegistrarEntrenamientos();
        }
        return _instancia;
    }
    
    public ArrayList<Entrenamiento> getEntrenamientos() {
        return _entrenamientos;
    }
    
    public void nuevoEntrenamiento(Entrenamiento entrenamiento) {
        _entrenamientos.add(entrenamiento);
        guardar();
    }
    
    public void eliminarEntrenamiento(String codigo) {
        _entrenamientos.removeIf(entrenamiento -> entrenamiento.getCodigoEntrenamiento().equalsIgnoreCase(codigo));
        guardar();
    }
    
    public void modificarEntrenamiento(Entrenamiento entrenamientoModificado) {
        for (int i = 0; i < _entrenamientos.size(); i++) {
            if (_entrenamientos.get(i).getCategoriaEntrenamiento().equalsIgnoreCase(entrenamientoModificado.getCategoriaEntrenamiento())) {
                _entrenamientos.set(i, entrenamientoModificado);
                break;
            }
        }
        guardar();
    }
    
    private void guardar() {
        try (BufferedWriter guardar = new BufferedWriter(new FileWriter("Entrenamiento.txt"))) {
            for (Entrenamiento e : _entrenamientos) {
                guardar.write(e.toString());
                guardar.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al aguardar entrenamientos: " + e);
        }
    }
    
    private void cargar() {
        File archivo = new File("Entrenamiento.txt");
        if (!archivo.exists()) return;

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                try {
                    _entrenamientos.add(Entrenamiento.fromString(linea));
                } catch (IllegalArgumentException e) {
                    System.out.println("Línea inválida en archivo: " + linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar entrenamientos: " + e.getMessage());
        }
    }
}
