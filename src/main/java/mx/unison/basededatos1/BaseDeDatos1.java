/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.unison.basededatos1;

/**
 *
 * @author MI PC
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
public class BaseDeDatos1 {

    public static void main(String[] args) {
        String archivo = "codigos_postales_hmo.csv";
        Map<String, Integer> conteo = new TreeMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                if (datos.length < 2) continue;

                String cp = datos[0].trim();  
                conteo.put(cp, conteo.getOrDefault(cp, 0) + 1);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        for (Map.Entry<String, Integer> entry : conteo.entrySet()) {
            System.out.println("Codigo postal: " + entry.getKey() + " - Numero de asentamientos: " + entry.getValue());
        }
    }
}