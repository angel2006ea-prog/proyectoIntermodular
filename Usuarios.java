/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectinter;

/**
 * Creación de la clase Usuarios
 * @author ciclosm
 * @version 2.0
 * @since 1.0
 */
public class Usuarios{
    
    /**
     * dni de los usuarios
     */
    private String dni;
    
    /**
     * nombre de los usuarios
     */
    private String nombre;
    
    /**
     * apellidos de los usuarios
     */
    private String apellidos;
    
    /**
     * Es el Constructor de Usuarios
     * 
     * <p>Inicializara una clase con todos los datos del usuario siendo estos
     * el dni, su nombre, y sus apellidos.</p>
     * 
     * @param dni  Instancia el dni.
     * @param nombre Instancia el nombre.
     * @param apellidos Instancia el apellido.
     */
    public Usuarios(String dni, String nombre, String apellidos){
        
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
    }
    
    //setters
    
    /**
     *setter de dni.
     * @param dni  Instancia el dni.
     */
    public void setDni(String dni){
        this.dni = dni;
    }
    
    /**
     * setter de nombre.
     * @param nombre Instancia el nombre.
     */
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    /**
     * setter de apellidos.
     * @param apellidos Instancia los apellidos.
     */
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }
    
    /**
     * muestra toda la información
     * @return junta dni + nombre + apellidos
     */
    public String mostrar_Usuario(){
        return "dni: " + dni + " nombre: " + nombre + " apellidos: " + apellidos;
    }
}