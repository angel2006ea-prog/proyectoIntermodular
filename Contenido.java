/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectinter;

/**
 * Creación de la clase Contenido
 * @author ciclosm
 * @version 2.0
 * @since 1.0
 */
public class Contenido{
    /**
     * nombre del curso
     */
     private String Nom_curso;
     
     /**
      * nombre del contenido
      */
    private String nombre;
    
    /**
     * tipo de contenido
     */
    private String tipo;
    
    /**
     * Constructor de Contenido
     * <p>Inicializara una clase con todos los datos del contenido siendo estos
     * el nombre del curso, nombre del contenido y el tipo de contenido.</p>
     * @param Nom_curso Estancia el nombre del curso.
     * @param nombre Estancia el nombre del archivo.
     * @param tipo Estancia el tipo de fichero.
     */
    public Contenido(String Nom_curso, String nombre, String tipo){
        
        this.Nom_curso = Nom_curso;
        this.nombre = nombre;
        this.tipo = tipo;
    }
    
    //setters
    
    /**
     * setter de Nom_curso
     * @param Nom_curso  Estancia el nombre del curso.
     */
    public void setNom_curso(String Nom_curso){
        this.Nom_curso = Nom_curso;
    }
    
    /**
     * setter de nombre
     * @param nombre Estancia el nombre del archivo.
     */
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    /**
     * setter de tipo
     * @param tipo Estancia el tipo de fichero.
     */
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    
    //Getters
    
    /**
     * getter de Nom_curso
     * @return devuelve el nombre del curso.
     */
     public String getNom_curso(){
        return Nom_curso;
    }
     
    /**
     * getter de nombre
     * @return nombre devuelve el nombre del archivo.
     */
    public String getNombre(){
        return nombre;
    }
    
    /**
     * getter de tipo
     * @return devuelve el tipo de archivo.
     */
    public String getTipo(){
        return tipo;
    }
    
    /**
     * junta nombre + tipo
     * @return Muestra el nombre del archivo al completo.
     */
    public String MostrarArchivo(){
        return nombre + "." + tipo;
    }
}