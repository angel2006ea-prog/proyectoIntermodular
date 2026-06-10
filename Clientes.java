//Clientes
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectinter;

/**
 * creación de la clase clientes
 * @author ciclosm
 * @version 2.0
 * @since 1.0
 */
public class Clientes{
    
    /**
     * dni de clientes.
     */
    protected String dni;
    
    /**
     * nombre de clientes.
     */
    protected String nombre;
    
    /**
     * apellidos de clientes.
     */
    protected String apellidos;
    
    /**
     * numero de cursos del cliente.
     */
    private int num_cursos;
    
    //Constructor
    /**
     * Es el constructor de Clientes
     ** <p>Inicializara una clase con todos los datos del cliente siendo estos
     * el dni, su nombre, sus apellidos y el numero de cursos los cuales esta siguiendo.</p>
     * @param dni Estancia el dni de clientes.
     * @param nombre Estancia el nombre de clientes.
     * @param apellidos Estancia los apellidos de clientes
     * @param num_cursos Instancia de numero de cursos de clientes.
     */
    public Clientes(String dni, String nombre, String apellidos, int num_cursos){
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.num_cursos = num_cursos;
    }
    
    /**
     * setter de dni
     * @param dni Estancia el dni de clientes.
     */
    public void setDni(String dni){
        this.dni = dni;
    }
    
    /**
     * setter de nombre
     * @param nombre Estancia el nombre de clientes.
     */
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    /**
     * setter de apellidos
     * @param apellidos Estancia los apellidos de clientes.
     */
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }
    
    /**
     * setter de num_cursos
     * @param num_cursos Instancia de numero de cursos de clientes.
     */
    public void setNum_cursos(int num_cursos){
        this.num_cursos = num_cursos;
    }
    
    //Getters
    
    /**
     * getter de dni
     * @return devuelve el dni del cliente.
     */
    public String getDni(){
        return dni;
    }
    
    /**
     * getter de nombre
     * @return  devuelve el nombre del cliente.
     */
    public String getNombre(){
        return nombre;
    }
    
    /**
     * getter de Apellidos
     * @return devuelve los apellidos del cliente.
     */
    public String getApellidos(){
        return apellidos;
    }
    
    /**
     * getter de Num_cursos
     * @return devuelve el numero de cursos del cliente.
     */
    public int getNum_cursos(){
        return num_cursos;
    }
    
    /**
     * devuelve el nombre completo
     * @return el nombre completo del cliente que es nombre + apellido
     * @throws NullPointerException si ocurre algun error de lectura
     */
    public String Nom_completo(){
        if (nombre == null || apellidos == null){
            throw new NullPointerException("nombre o apellidos nulos");
        }else{
            return nombre + " " + apellidos;
        }
    }
}