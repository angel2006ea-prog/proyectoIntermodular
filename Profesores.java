/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectinter;

/**
  * Ceación de la clase Profesores
  * @author Angel
  * @version 2.0
  * @since 1.0
  */


public class Profesores{
    
    /**
     * dni del profesor.
     */
    private String dni;
    
    /**
     * nombre del profesor.
     */
    private String nombre;
    
    /**
     * apellidos del profesor.
     */
    private String apellidos;
    
    /**
     * nombre del curso del profesor
     */
    private String nom_curso;
    
    //Constructor
    
    /**
     * Es el constructor de Profesores
     * 
     * <p>Inicializara una clase con todos los datos del profesor siendo estos
     * el dni, su nombre, sus apellidos y el nombre del curso que el enseña.</p>
     * 
     * @param dni Instancia el DNI del profesor.
     * @param nombre Instancia el nombre del profesor.
     * @param apellidos Instancia el apellido del profesor.
     * @param nom_curso Instancia el nombre del curso del profesor.
     */
    public Profesores(String dni, String nombre, String apellidos, String nom_curso){
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.nom_curso = nom_curso;
    }
    
    //Setters
    
    /**
     * setter de dni.
     * 
     * @param dni Instancia el dni del profesor.
     */
    public void setDni(String dni){
        this.dni = dni;
    }
    
    /**
     * setter de nombre.
     * 
     * @param nombre Instancia el nombre del profesor.
     */
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    /**
     * setter de apellidos.
     * 
     * @param apellidos Instancia los apellidos del profesor.
     */
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }
    
    /**
     * setter del nombre de curso.
     * 
     * @param nom_curso Instancia el nombre del curso del profesor.
     */
    public void setNom_curso(String nom_curso){
        this.nom_curso = nom_curso;
    }
    
    //Getters
    
    /**
     * getter de dni
     * 
     * @return devuelve el dni del profesor
     */
    public String getDni(){
        return dni;
    }
    
    /**
     * getter de nombre
     * 
     * @return devuelve el nombre del profesor
     */
    public String getNombre(){
        return nombre;
    }
    
    /**
     * getter de apellidos
     * 
     * @return devuelve los apellidos del profesor.
     */
    public String getApellidos(){
        return apellidos;
    }
    
    /**
     * getter de apellidos
     * @return devuelve el nombre del curso del profesor
     */
    public String getNom_curso(){
        return nom_curso;
    }
    
    /**
     * junta nombre y apellidos, ya no se utiliza, utiliza mostrarUsuarios de la clase usuarios.
     * @deprecated 
     * @since 1.5
     * @return devuelve un string con el nombre completo de la persona
     */
    @Deprecated
    public String Nom_completo(){
        return nombre + " " + apellidos;
    }
}