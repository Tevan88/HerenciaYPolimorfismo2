/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package herenciapolimorfismoejercicio2;

import java.util.ArrayList;

/**
 *
 * @author Esteban
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Figura> figuras = new ArrayList<>();
        
        figuras.add(new Circulo(5, "Circulo"));
        figuras.add(new Circulo(8, "Circulo"));
        figuras.add(new Rectangulo(4, 2, "Rectangulo"));   
        figuras.add(new Rectangulo(7, 5, "Rectangulo"));
        
        for (Figura figura : figuras) {
            System.out.println(figura.calcularArea());
        }
                
    }
    
}
