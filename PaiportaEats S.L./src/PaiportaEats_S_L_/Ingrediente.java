package PaiportaEats_S_L_;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table
public  class Ingrediente {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "Descripción", nullable = true)
    private String descripcion;
    @Column(name = "precio", nullable = false)
    private BigDecimal precio;
    @Column(name = "Disponible", nullable = false)
    private Boolean disponible;

    public Ingrediente(){

    }
    public Ingrediente(String nombre, String descripcion, BigDecimal precio, Boolean disponible){
        this.nombre = nombre;
        this.descripcion=descripcion;
        this.precio=precio;
        this.disponible=disponible;
    }
    public int getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public BigDecimal getPrecio(){
        return precio;
    }
    public Boolean getDisponible(){
        return disponible;
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setDescripcion(String descripcion){
        this.descripcion=descripcion;
    }
    public void setPrecio(BigDecimal precio){
        this.precio=precio;
    }
    public void setDisponible(boolean disponible){
        this.disponible=disponible;
    }


}
