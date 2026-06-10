/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectinter;

/**
 * Creacion de la clase principal
 * @author Ángel Estevan
 * @version 2.0
 * @since 1.0
 */

public class ProyectInter {

    /**
     * Instanciamiento de la clase principal
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Profesores prof1 = new Profesores("741542678N", "Ricardo", "Cantó Abat", "Taxidermia");
        Clientes cli1 = new Clientes("375189001T", "Ángel", "Estevan Aguilera", 3);
        Usuarios usu1 = new Usuarios("375189001T", "Ángel", "Estevan Aguilera");
        Contenido cont1 = new Contenido("Taxidermia","Tema1","oft");
        
        prof1.getNombre();
        cli1.getNum_cursos();
        usu1.mostrar_Usuario();
        cont1.MostrarArchivo();
        // TODO code application logic here
    }
    
}






