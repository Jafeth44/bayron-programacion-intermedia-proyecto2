/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistencia;

import clases.CategoriaMenor;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import clases.Deportista;
import clases.PrimerEquipo;

/**
 *
 * @author Bayron Ocampo
 */
public class RegistroDeportistas {
    private static RegistroDeportistas _instancia;
    private final ArrayList<Deportista> _deportistas;
    
    private RegistroDeportistas() {
        _deportistas = new ArrayList<>();
        cargar();
    }
    
    public static RegistroDeportistas getInstancia() {
        if (_instancia == null) {
            _instancia = new RegistroDeportistas();
        }
        return _instancia;
    }
    
    public ArrayList<Deportista> getDeportistas() {
        return _deportistas;
    }
    
    public void agregarDeportista(Deportista deportista) {
        _deportistas.add(deportista);
        guardar();
    }
    
    public void eliminarDeportista(Deportista deportista) {
        _deportistas.remove(deportista);
        guardar();
    }

    private void guardar() {
        try (BufferedWriter guardar = new BufferedWriter(new FileWriter("Jugadores.txt"))) {
            for (Deportista d : _deportistas) {
                guardar.write(d.toString());
                guardar.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al aguardar jugadores: " + e);
        }
    }
    
    private void cargar() {
        File archivo = new File("Jugadores.txt");
        if (!archivo.exists()) return;

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                try {
                    String[] partes = linea.split("---");
                    if (partes.length < 7) {
                        System.out.println("Línea inválida: no tiene suficientes elementos: " + linea);
                        continue;
                    }

                    // Verifica la categoría y agrega el deportista adecuado
                    if (partes[0].equals("primer equipo")) {
                        _deportistas.add(PrimerEquipo.fromString(linea));
                    } else if (partes[0].equals("categoria menor")) {
                        _deportistas.add(CategoriaMenor.fromString(linea));
                    } else {
                        System.out.println("Categoría no válida en la línea: " + linea);
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Línea inválida en archivo: " + linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar jugadores: " + e.getMessage());
        }
    }
}
